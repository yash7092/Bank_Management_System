import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class BalanceEnquiry extends JFrame implements ActionListener {
    String pinnumber;
    JButton back;
    BalanceEnquiry(String pinnumber){
        setSize(900,900);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(null);
        getContentPane().setBackground(Color.white);

        this.pinnumber = pinnumber;
//        this.formno = formno;

        addGuiComponents();
    }

    public void addGuiComponents()
    {
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900,900,Image.SCALE_DEFAULT);
        ImageIcon i3  = new ImageIcon(i2);

        JLabel image = new JLabel(i3);
        image.setBounds(0,0,900,900);
        add(image);

        JLabel text = UtilityComponents.getLAbelContent("Your Balance:",170,450,700,35,"System",Font.BOLD,16);
        text.setForeground(Color.WHITE);
        image.add(text);

        String amount =  getbalance();

        JLabel balance = UtilityComponents.getLAbelContent(amount,355,450,700,35,"System",Font.BOLD,16);
        balance.setForeground(Color.WHITE);
        image.add(balance);

        back = UtilityComponents.getButton("Back",355,520,150,30,Color.WHITE,Color.BLACK);
        back.addActionListener(this);
        image.add(back);
    }



    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==back)
        {
            setVisible(false);
            new Transactions(pinnumber).setVisible(true);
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
