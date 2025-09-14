import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener {

    JButton loginButton,clearButton,signUpButton;
    JTextField cardTextField;
    JPasswordField pinPasswordField;

    Login(){
        super("Bank Management System");
        setSize(800,480);
        setLocationRelativeTo(null);
        setLayout(null);

        getContentPane().setBackground(Color.WHITE);
        addGuiComponents();
    }

    public void addGuiComponents()
    {
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/logo.jpg"));
        Image i2 = i1.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel imglabel = new JLabel(i3);
        imglabel.setBounds(70,10,100,100);
        add(imglabel);
    

        // Labels
        JLabel welcomeLabel = UtilityComponents.getLAbelContent("Welcome To The ATM",200,40,500,40,"Osward",Font.BOLD,38);
        JLabel cardNoLabel = UtilityComponents.getLAbelContent("Card No.",120,150,150,30,"Raleway",Font.BOLD,28);
        JLabel pinLabel = UtilityComponents.getLAbelContent("Pin",120,220,150,30,"Raleway",Font.BOLD,28);


        // Text Fields
        cardTextField = UtilityComponents.getTextArea(300,150,230,30);
        pinPasswordField = UtilityComponents.getPasswordFeild(300,225,230,30);

        //Buttons
        loginButton = UtilityComponents.getButton("SIGN IN",300,300,100,30,Color.BLACK,Color.WHITE);
        loginButton.addActionListener(this);

        clearButton = UtilityComponents.getButton(
                "CLEAR",
                430,
                300,
                100,
                30,
                Color.BLACK,
                Color.WHITE
        );
        clearButton.addActionListener(this);
        
        signUpButton = UtilityComponents.getButton(
                "SIGN UP",
                300,
                350,
                230,
                30,
                Color.BLACK,
                Color.WHITE
        );
        signUpButton.addActionListener(this);

        //add components
        add(welcomeLabel);
        add(cardNoLabel);
        add(pinLabel);
        add(cardTextField);
        add(pinPasswordField);
        add(loginButton);
        add(clearButton);
        add(signUpButton);

    }


    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == clearButton)
        {
            cardTextField.setText("");
            pinPasswordField.setText("");
        } else if (e.getSource() == loginButton) {
            Conn conn = new Conn();
            String cardnumber = cardTextField.getText();
            String pin = pinPasswordField.getText();

            String query = "SELECT * FROM login WHERE cardnumber = '" + cardnumber + "' AND pin = '" + pin + "'  ";

            try {
                ResultSet rs = conn.s.executeQuery(query);
                if (rs.next()) {
                    setVisible(false);
                    new Transactions(pin).setVisible(true);
                }
            } catch (Exception ex) {
                System.out.println(ex);
            }
        }
        else if (e.getSource() == signUpButton){
            setVisible(false);
            new SignUpOne().setVisible(true);
        }
    }
}
