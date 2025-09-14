import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class signupThree extends JFrame implements ActionListener {

    JRadioButton saving,current,fd,rd;
    ButtonGroup groupaccount;

    JCheckBox c1,c2,c3,c4,c5,c6,c7;

    JButton submit,cancel;

    String formno;

    signupThree(String formno)
    {
        setTitle("page 3: Account Details");
        setSize(850,820);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(null);
        getContentPane().setBackground(Color.white);

        this.formno = formno;

        addGuiComponents();
    }

    public void addGuiComponents()
    {
        JLabel AdditionalDetails = UtilityComponents.getLAbelContent(
                "Page 2: Additional Details",
                280,
                40,
                400,
                30,
                "Raleway",
                Font.BOLD,
                22
        );
        add(AdditionalDetails);

        JLabel type = UtilityComponents.getLAbelContent(
                "Account Type",
                100,
                140,
                200,
                30,
                "Raleway",
                Font.BOLD,
                22
        );
        add(type);

        saving = UtilityComponents.getRadioButton("Saving Account",100,180,150,20);
        add(saving);

        fd = UtilityComponents.getRadioButton("Fixed Deposit Account",350,180,250,20);
        add(fd);

        current = UtilityComponents.getRadioButton("Current Account",100,220,150,20);
        add(current);

        rd = UtilityComponents.getRadioButton("Recurring Deposit Account",350,220,250,20);
        add(rd);

        groupaccount = new ButtonGroup();
        groupaccount.add(saving);
        groupaccount.add(fd);
        groupaccount.add(current);
        groupaccount.add(rd);

        JLabel card = UtilityComponents.getLAbelContent(
                "Card Number:",
                100,
                300,
                200,
                30,
                "Raleway",
                Font.BOLD,
                22
        );
        add(card);

        JLabel cardnumber = UtilityComponents.getLAbelContent(
                "XXXX-XXXX-XXXX-2345",
                330,
                300,
                300,
                30,
                "Raleway",
                Font.BOLD,
                22
        );
        add(cardnumber);

        JLabel carddetail = UtilityComponents.getLAbelContent(
                "Your 16 Digit Card Number",
                100,
                330,
                300,
                20,
                "Raleway",
                Font.BOLD,
                12
        );
        add(carddetail);

        JLabel pin = UtilityComponents.getLAbelContent(
                "Pin:",
                100,
                370,
                200,
                30,
                "Raleway",
                Font.BOLD,
                22
        );
        add(pin);

        JLabel pinnumber = UtilityComponents.getLAbelContent(
                "XXXX",
                330,
                370,
                300,
                30,
                "Raleway",
                Font.BOLD,
                22
        );
        add(pinnumber);

        JLabel pindetail = UtilityComponents.getLAbelContent(
                "Your 4 Digit Password",
                100,
                400,
                300,
                20,
                "Raleway",
                Font.BOLD,
                12
        );
        add(pindetail);

        JLabel services = UtilityComponents.getLAbelContent(
                "Services Required",
                100,
                450,
                200,
                30,
                "Raleway",
                Font.BOLD,
                22
        );
        add(services);

        c1 = UtilityComponents.getChexBox("ATM CARD",100,500,200,30);
        add(c1);
        c2 = UtilityComponents.getChexBox("INTERNET BANKING",350,500,200,30);
        add(c2);
        c3 = UtilityComponents.getChexBox("MOBILE BANKING",100,550,200,30);
        add(c3);
        c4 = UtilityComponents.getChexBox("EMAIL & SMS ALERT",350,550,200,30);
        add(c4);
        c5 = UtilityComponents.getChexBox("Cheque Book",100,600,200,30);
        add(c5);
        c6 = UtilityComponents.getChexBox("E Statement",350,600,200,30);
        add(c6);
        c7 = UtilityComponents.getChexBox("I Herby declares that above entered details are correct to the best of my Knowledge",100,680,700,30);
        add(c7);

        submit = UtilityComponents.getButton("Submit",250,720,100,30,Color.BLACK,Color.WHITE);
        submit.addActionListener(this);
        cancel = UtilityComponents.getButton("Cancel",420,720,100,30,Color.BLACK,Color.WHITE);
        cancel.addActionListener(this);

        add(submit);
        add(cancel);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == submit)
        {
            String accounttype = null;
            if (saving.isSelected()){
                accounttype = "Saving Account";
            }
            else if (fd.isSelected()){
                accounttype = "Fixed Deposit Account";
            }else if (current.isSelected()){
                accounttype = "Current Account";
            }
            else if (rd.isSelected()){
                accounttype = "Reccurring Deposit Account";
            }

            Random random = new Random();
            String cardnumber ="" + Math.abs((random.nextLong() % 90000000L) + 5040936000000000L);

            String pinnumber = "" + Math.abs((random.nextLong() % 9000L)+1000L);

            if (accounttype == null) {
                JOptionPane.showMessageDialog(null, "Account Type is Required");
                return;
            }

            if (!c7.isSelected()) {
                JOptionPane.showMessageDialog(null, "Please confirm the declaration before submitting.");
                return;
            }

            String facility = "";
            if (c1.isSelected()) facility += " ATM CARD";
            if (c2.isSelected()) facility += " INTERNET BANKING";
            if (c3.isSelected()) facility += " MOBILE BANKING";
            if (c4.isSelected()) facility += " EMAIL & SMS ALERT";
            if (c5.isSelected()) facility += " Cheque Book";
            if (c6.isSelected()) facility += " E Statement";

            try {

                if (accounttype.equals("")){
                    JOptionPane.showMessageDialog(null,"Account Type is Required");
                }
                else {
                    Conn c = new Conn();
                    String query1 = "INSERT INTO signupthree VALUES('" + formno + "', '" + accounttype + "', '" + cardnumber + "', '" +
                            pinnumber + "', '" + facility + "')";
                    String query2 = "INSERT INTO login VALUES('" + formno + "', '" + cardnumber + "', '" + pinnumber + "')";

                    c.s.executeUpdate(query1);
                    c.s.executeUpdate(query2);

                    JOptionPane.showMessageDialog(null,"Card Number: "+cardnumber+"\n Pin: "+pinnumber);

                    setVisible(false);
                    new Deposit(pinnumber).setVisible(true);
                }


            } catch (Exception ex) {
                System.out.println(e);
            }


        } else if (e.getSource() == cancel) {
            setVisible(false);
            new Login().setVisible(true);
        }
    }
    
}
