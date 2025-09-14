import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.Date;

public class Deposit extends JFrame implements ActionListener
{
    JTextField amount;
    JButton deposit,back;
    String pinnumber;
    Deposit(String pinnumber)
    {
        setTitle("Transactions page");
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

        JLabel text = UtilityComponents.getLAbelContent(
                "Enter The Amount you want to deposit",
                180,
                300,
                400,
                20,
                "System",
                Font.BOLD,
                16
        );
        text.setForeground(Color.white);
        image.add(text);

        amount = UtilityComponents.getTextArea(170,350,320,20);
        amount.setFont(new Font("Raleway",Font.BOLD,22));
        image.add(amount);

        deposit = UtilityComponents.getButton(
                "Deposit",
                355,
                485,
                150,
                30,
                Color.WHITE,
                Color.BLACK
        );
        deposit.addActionListener(this);
        image.add(deposit);

        back = UtilityComponents.getButton(
                "Back",
                355,
                520,
                150,
                30,
                Color.WHITE,
                Color.BLACK
        );
        back.addActionListener(this);
        image.add(back);
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()== deposit)
        {
            String number = amount.getText();
            Date date = new Date();
            String type = "Deposit";
            if (number.equals(""))
            {
                JOptionPane.showMessageDialog(null,"Please Enter Amount You want to Deposit");
            }
            else
            {
                try {
                    Conn conn = new Conn();
                    String query = "INSERT INTO bank VALUES('"+pinnumber+"', '"+date+"' , '"+type+"','"+number+"')";
                    conn.s.executeUpdate(query);
                    JOptionPane.showMessageDialog(null,"Rs "+number+" Deposited Succesfully");
                    setVisible(false);
                    new Transactions(pinnumber).setVisible(true);
                } catch (SQLException ex) {
//                    throw new RuntimeException(ex);
                    System.out.println(ex);
                }
            }
        }
        else  if (e.getSource()==back)
        {
            setVisible(false);
            new Transactions(pinnumber).setVisible(true);
        }
    }
}
