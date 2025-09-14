import javax.swing.*;
import java.awt.*;
import java.sql.ResultSet;

public class MiniStatement extends JFrame {
    String pinnumber;
    JLabel card, mini;
    JTextArea transactionsArea;

    MiniStatement(String pinnumber) {
        setSize(400, 600);
        setLocation(100,100);
        setResizable(false);
        setLayout(null);
        getContentPane().setBackground(Color.white);

        this.pinnumber = pinnumber;

        addGuiComponents();
    }

    public void addGuiComponents() {
        JLabel bank = UtilityComponents.getLAbelContent("Indian Bank", 150, 20, 200, 30, "System", Font.BOLD, 20);
        add(bank);

        card = UtilityComponents.getLAbelContent("", 20, 60, 350, 20, "System", Font.PLAIN, 14);
        add(card);

        JLabel balanceLabel = UtilityComponents.getLAbelContent("", 20, 100, 350, 30, "System", Font.BOLD, 14);
        add(balanceLabel);

        mini = UtilityComponents.getLAbelContent("", 20, 170, 400, 200, "System", Font.PLAIN, 14);
        add(mini);



        // Populate data
        getCardNumber();
        getTransactions();
        balanceLabel.setText("Current Balance: ₹ " + getbalance());
    }

    public void getCardNumber() {
        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("SELECT * FROM login WHERE pin = '" + pinnumber + "'");
            while (rs.next()) {
                String fullCard = rs.getString("cardnumber");
                card.setText("Card Number: " + fullCard.substring(0, 4) + "XXXXXXXX" + fullCard.substring(12));
            }
        } catch (Exception e) {
            System.out.println("Error fetching card number: " + e);
        }
    }

    public void getTransactions() {
        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("SELECT * FROM bank WHERE pin = '" + pinnumber + "' ORDER BY date DESC LIMIT 5");

            StringBuilder html = new StringBuilder();
            html.append("<html>");

            while (rs.next()) {
                html.append(rs.getString("date"))
                        .append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;")
                        .append(rs.getString("type"))
                        .append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;")
                        .append(rs.getString("amount"))
                        .append("<br><br>");
            }

            html.append("</html>");
            mini.setText(html.toString());

        } catch (Exception e) {
            System.out.println("Error fetching transactions: " + e);
        }
    }


    public String getbalance(){
        String bal = "0";
        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("SELECT * FROM bank WHERE pin = '"+pinnumber+"'");
            int balance = 0;
            while (rs.next())
            {
                if (rs.getString("type").equals("Deposit")) {
                    balance += Integer.parseInt(rs.getString("amount"));
                }
                else {
                    balance -= Integer.parseInt(rs.getString("amount"));
                }
            }
            bal = String.valueOf(balance);
        }
        catch (Exception e)
        {
            System.out.println(e);
        }
        return bal;
    }


}
