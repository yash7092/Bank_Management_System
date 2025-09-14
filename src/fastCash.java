import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class fastCash extends JFrame implements ActionListener {

    JButton rs100,rs500,rs1000,rs2000,rs5000,rs10000,back;
    String pinnumber;

    fastCash(String pinnumber)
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

    public void addGuiComponents(){
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900,900,Image.SCALE_DEFAULT);
        ImageIcon i3  = new ImageIcon(i2);

        JLabel image = new JLabel(i3);
        image.setBounds(0,0,900,900);
        add(image);

        JLabel text = UtilityComponents.getLAbelContent("SELECT WITHDRAWAL AMOUNT",220,300,700,35,"System",Font.BOLD,16);
        text.setForeground(Color.WHITE);
        image.add(text);

        rs100 = UtilityComponents.getButton("RS 100",170,415,150,30,Color.WHITE,Color.BLACK);
        rs100.addActionListener(this);
        image.add(rs100);

        rs500 = UtilityComponents.getButton("RS 500",355,415,150,30,Color.WHITE,Color.BLACK);
        rs500.addActionListener(this);
        image.add(rs500);

        rs1000 = UtilityComponents.getButton("Rs 1000",170,450,150,30,Color.WHITE,Color.BLACK);
        rs1000.addActionListener(this);
        image.add(rs1000);

        rs2000 = UtilityComponents.getButton("Rs 2000",355,450,150,30,Color.WHITE,Color.BLACK);
        rs2000.addActionListener(this);
        image.add(rs2000);

        rs5000 = UtilityComponents.getButton("Rs 5000",170,485,150,30,Color.WHITE,Color.BLACK);
        rs5000.addActionListener(this);
        image.add(rs5000);

        rs10000 = UtilityComponents.getButton("Rs 10000",355,485,150,30,Color.WHITE,Color.BLACK);
        rs10000.addActionListener(this);
        image.add(rs10000);

        back = UtilityComponents.getButton("Back",355,520,150,30,Color.WHITE,Color.BLACK);
        back.addActionListener(this);
        image.add(back);

        setUndecorated(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == back){
            setVisible(false);
            new Transactions(pinnumber).setVisible(true);
        }
        else{
            String amount = ((JButton)e.getSource()).getText().substring((3));
            Conn c = new Conn();
            try {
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

                if (e.getSource() != back && balance < Integer.parseInt(amount))
                {
                    JOptionPane.showMessageDialog(null,"Insufficient Balance");
                    return;
                }

                Date date = new Date();
                String query = "INSERT INTO bank VALUES('"+pinnumber+"', '"+date+"','withdrawal', '"+amount+"')";
                c.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null,"RS "+amount+" Debited Successfully");

                setVisible(false);
                new Transactions(pinnumber).setVisible(true);
            }
            catch (Exception ex)
            {
                System.out.println(ex);
            }
        }
    }

}
