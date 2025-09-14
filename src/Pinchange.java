import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Pinchange extends JFrame implements ActionListener {
    JTextField currentpin,newpin;
    String pinnumber;
    JButton back,changepin;
    Pinchange(String pinnumber)
    {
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

        JLabel text = UtilityComponents.getLAbelContent("Change Pin",300,300,700,35,"System",Font.BOLD,16);
        text.setForeground(Color.WHITE);
        image.add(text);


        JLabel currentpinLabel = UtilityComponents.getLAbelContent("Enter Current Pin:",170,415,150,30,"System",Font.BOLD,16);
        currentpinLabel.setForeground(Color.WHITE);
        image.add(currentpinLabel);

        currentpin = UtilityComponents.getTextArea(355,415,150,30);
        currentpin.addActionListener(this);
        image.add(currentpin);

        JLabel newpinLabel = UtilityComponents.getLAbelContent("Enter New Pin:",170,450,200,30,"System",Font.BOLD,16);
        newpinLabel.setForeground(Color.WHITE);
        image.add(newpinLabel);

        newpin = UtilityComponents.getTextArea(355,450,150,30);
        newpin.addActionListener(this);
        image.add(newpin);
//        rs100 = UtilityComponents.getButton("RS 100",170,415,150,30,Color.WHITE,Color.BLACK);
//        rs100.addActionListener(this);
//        image.add(rs100);

        changepin = UtilityComponents.getButton("Pin Change",170,520,150,30,Color.WHITE,Color.BLACK);
        changepin.addActionListener(this);
        image.add(changepin);

        back = UtilityComponents.getButton("Back",355,520,150,30,Color.WHITE,Color.BLACK);
        back.addActionListener(this);
        image.add(back);

    }


    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == back) {
            setVisible(false);
            new Transactions(pinnumber).setVisible(true);
        } else if (e.getSource() == changepin) {
            try {
                String currentPinText = currentpin.getText();
                String newPinText = newpin.getText();

                if (currentPinText.equals("") || newPinText.equals("")) {
                    JOptionPane.showMessageDialog(null, "Enter both Current and New PIN");
                    return;
                }

                if (!currentPinText.equals(pinnumber)) {
                    JOptionPane.showMessageDialog(null, "Incorrect Current PIN");
                    return;
                }

                if (!newPinText.matches("\\d{4}")) {
                    JOptionPane.showMessageDialog(null, "New PIN must be 4 digits and numeric");
                    return;
                }

                Conn c = new Conn();
                String query1 = "UPDATE login SET pin='" + newPinText + "' WHERE pin='" + pinnumber + "'";
                String query2 = "UPDATE bank SET pin='" + newPinText + "' WHERE pin='" + pinnumber + "'";
                String query3 = "UPDATE signupthree SET pinnumber='" + newPinText + "' WHERE pinnumber='" + pinnumber + "'";
                c.s.executeUpdate(query1);
                c.s.executeUpdate(query2);
                c.s.executeUpdate(query3);

                JOptionPane.showMessageDialog(null, "Your PIN has been changed successfully.");
                setVisible(false);
                new Login().setVisible(true);

            } catch (Exception ex) {
                System.out.println(ex);
            }
        }
    }


    public static void main(String[] args) {
        new Pinchange("").setVisible(true);
    }
}
