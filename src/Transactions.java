import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Transactions extends JFrame implements ActionListener {

    JButton deposite,widrawl,fastcash,ministatement,pinchange,balanceenquiry,exit;
    String pinnumber;

    Transactions(String pinnumber)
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

    public void addGuiComponents(){
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900,900,Image.SCALE_DEFAULT);
        ImageIcon i3  = new ImageIcon(i2);

        JLabel image = new JLabel(i3);
        image.setBounds(0,0,900,900);
        add(image);

        JLabel text = UtilityComponents.getLAbelContent("Please select your Transaction",220,300,700,35,"System",Font.BOLD,16);
        text.setForeground(Color.WHITE);
        image.add(text);

        deposite = UtilityComponents.getButton("Deposit",170,415,150,30,Color.WHITE,Color.BLACK);
        deposite.addActionListener(this);
        image.add(deposite);

        widrawl = UtilityComponents.getButton("Cash Withdraw",355,415,150,30,Color.WHITE,Color.BLACK);
        widrawl.addActionListener(this);
        image.add(widrawl);

        fastcash = UtilityComponents.getButton("Fast Cash",170,450,150,30,Color.WHITE,Color.BLACK);
        fastcash.addActionListener(this);
        image.add(fastcash);

        ministatement = UtilityComponents.getButton("Mini Statement",355,450,150,30,Color.WHITE,Color.BLACK);
        ministatement.addActionListener(this);
        image.add(ministatement);

        pinchange = UtilityComponents.getButton("Pin Change",170,485,150,30,Color.WHITE,Color.BLACK);
        pinchange.addActionListener(this);
        image.add(pinchange);

        balanceenquiry = UtilityComponents.getButton("Balance Enquiry",355,485,150,30,Color.WHITE,Color.BLACK);
        balanceenquiry.addActionListener(this);
        image.add(balanceenquiry);

        exit = UtilityComponents.getButton("Exit",355,520,150,30,Color.WHITE,Color.BLACK);
        exit.addActionListener(this);
        image.add(exit);

        setUndecorated(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == exit){
//            setVisible(false);
            System.exit(0);
        }
        else if(e.getSource() == deposite)
        {
            setVisible(false);
            new Deposit(pinnumber).setVisible(true);
        }
        else if(e.getSource() == widrawl)
        {
            setVisible(false);
            new withdrawl(pinnumber).setVisible(true);
        } else if (e.getSource() == fastcash) {
            setVisible(false);
            new fastCash(pinnumber).setVisible(true);
        }
        else if (e.getSource() == pinchange) {
            setVisible(false);
            new Pinchange(pinnumber).setVisible(true);
        }
        else if (e.getSource() == balanceenquiry) {
            setVisible(false);
            new BalanceEnquiry(pinnumber).setVisible(true);
        }
        else if (e.getSource() == ministatement) {
            new MiniStatement(pinnumber).setVisible(true);
        }
    }

}
