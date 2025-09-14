import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class SignUpOne extends JFrame implements ActionListener {

    JTextField nameTextField,fnameTextField,emailTextField,addressTextField,cityTextField,stateTextField,pinTextField;
    JRadioButton male,female,married,unmarried,other;
    ButtonGroup gendergroup,maritalgroup;
    JButton nextButton;
    long random;
    JDateChooser dateChooser;

    SignUpOne()
    {
        setSize(850,800);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(null);
        getContentPane().setBackground(Color.white);


        addGuiComponents();

    }

    public void addGuiComponents(){
        Random ran = new Random();
        random = Math.abs((ran.nextLong() % 9000L) + 1000L);

        JLabel formno = UtilityComponents.getLAbelContent(
                "APPLICATION FORM NO. "+random,
               140,
               20,
               600,
               40,
               "Raloway",
               Font.BOLD,
               40
        );

        JLabel personalDetails = UtilityComponents.getLAbelContent(
                "Page 1: Personal Details",
                290,
                60,
                400,
                30,
                "Raloway",
                Font.BOLD,
                22
        );


        JLabel name = UtilityComponents.getLAbelContent(
                "Name:",
                100,
                140,
                100,
                30,
                "Raloway",
                Font.BOLD,
                20
        );

        nameTextField = UtilityComponents.getTextArea(300,140,400,30);

        JLabel fname = UtilityComponents.getLAbelContent(
                "Father's Name:",
                100,
                190,
                200,
                30,
                "Raloway",
                Font.BOLD,
                20
        );
        fnameTextField = UtilityComponents.getTextArea(300,190,400,30);

        JLabel dob = UtilityComponents.getLAbelContent(
                "Date Of Birth:",
                100,
                240,
                200,
                30,
                "Raloway",
                Font.BOLD,
                20
        );
        dateChooser = new JDateChooser();
        dateChooser.setBounds(300,240,400,30);
        dateChooser.setForeground(new Color(105,105,105));


        JLabel gender = UtilityComponents.getLAbelContent(
                "Gender:",
                100,
                290,
                200,
                30,
                "Raloway",
                Font.BOLD,
                20
        );
        male = new JRadioButton("Male");
        male.setBounds(300,290,60,30);
        male.setBackground(Color.WHITE);

        female = new JRadioButton("Female");
        female.setBounds(450,290,120,30);
        female.setBackground(Color.white);

        gendergroup = new ButtonGroup();
        gendergroup.add(male);
        gendergroup.add(female);

        JLabel email = UtilityComponents.getLAbelContent(
                "Email Address:",
                100,
                340,
                200,
                30,
                "Raloway",
                Font.BOLD,
                20
        );
        emailTextField = UtilityComponents.getTextArea(300,340,400,30);

        JLabel marital = UtilityComponents.getLAbelContent(
                "Marital Status:",
                100,
                390,
                200,
                30,
                "Raloway",
                Font.BOLD,
                20
        );

        married = new JRadioButton("Married");
        married.setBounds(300,390,120,30);
        married.setBackground(Color.WHITE);

        unmarried = new JRadioButton("Unmarried");
        unmarried.setBounds(450,390,120,30);
        unmarried.setBackground(Color.white);

        other = new JRadioButton("Other");
        other.setBounds(600,390,120,30);
        other.setBackground(Color.white);

        maritalgroup = new ButtonGroup();
        maritalgroup.add(married);
        maritalgroup.add(unmarried);
        maritalgroup.add(other);

        JLabel address = UtilityComponents.getLAbelContent(
                "Address:",
                100,
                440,
                200,
                30,
                "Raloway",
                Font.BOLD,
                20
        );
        addressTextField = UtilityComponents.getTextArea(300,440,400,30);

        JLabel city = UtilityComponents.getLAbelContent(
                "City:",
                100,
                490,
                200,
                30,
                "Raloway",
                Font.BOLD,
                20
        );
        cityTextField = UtilityComponents.getTextArea(300,490,400,30);

        JLabel sate = UtilityComponents.getLAbelContent(
                "State:",
                100,
                540,
                200,
                30,
                "Raloway",
                Font.BOLD,
                20
        );
        stateTextField = UtilityComponents.getTextArea(300,540,400,30);

        JLabel pincode = UtilityComponents.getLAbelContent(
                "Pin Code:",
                100,
                590,
                200,
                30,
                "Raloway",
                Font.BOLD,
                20
        );
        pinTextField = UtilityComponents.getTextArea(300,590,400,30);


        nextButton = UtilityComponents.getButton("Next",600,660,100,30,Color.BLACK,Color.WHITE);
        nextButton.addActionListener(this);


        add(formno);
        add(personalDetails);
        add(name);
        add(fname);
        add(dob);
        add(gender);
        add(email);
        add(marital);
        add(address);
        add(city);
        add(sate);
        add(pincode);
        add(nameTextField);
        add(fnameTextField);
        add(emailTextField);
        add(addressTextField);
        add(cityTextField);
        add(stateTextField);
        add(pinTextField);
        add(dateChooser);
        add(male);
        add(female);
        add(married);
        add(unmarried);
        add(other);
        add(nextButton);

    }


    @Override
    public void actionPerformed(ActionEvent e) {
        String formno =""+ random;//long
        String name  = nameTextField.getText();
        String fname = fnameTextField.getText();
        String dob =((JTextField) dateChooser.getDateEditor().getUiComponent()).getText();
        String gender = null;
        if (male.isSelected())
        {
            gender = "Male";
        }
        else if (female.isSelected())
        {
            gender = "Female";
        }

        String email = emailTextField.getText();
        String marrital = null;

        if (married.isSelected())
        {
            marrital = "Married";
        } else if (unmarried.isSelected()) {
            marrital = "Unmarried";
        } else if (other.isSelected()) {
            marrital = "Other";
        }

        String address = addressTextField.getText();
        String city = cityTextField.getText();
        String state = stateTextField.getText();
        String pin = pinTextField.getText();

        try {
            if(name.equals(""))
            {
                JOptionPane.showMessageDialog(null,"Name is Required");
            }
            else {
                Conn c = new Conn();
                String query = "INSERT INTO signup VALUES('" + formno + "', '" + name + "', '" + fname + "', '" +
                        dob + "', '" + gender + "', '" + email + "', '" + marrital + "', '" + address + "', '" +
                        city + "', '" + state + "', '" + pin + "')";
                c.s.executeUpdate(query);

                setVisible(false);
                new signUpTwo(formno).setVisible(true);
            }
        } catch (Exception ex) {
            System.out.println(e);
        }
    }
}












