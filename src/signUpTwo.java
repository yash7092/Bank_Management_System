import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class signUpTwo extends JFrame implements ActionListener {

    JTextField panNumberTextField,AadharNumberTextField;
    JButton nextButton;
    JComboBox religionBox,categoryBox,incomeBox,qualificationBox,occupationBox;
    JRadioButton sYes,sNo,eYes,eNo;
    ButtonGroup seniorGroup,AccountGroup;

    String formno;

    signUpTwo(String formno)
    {
        setTitle("New Account Application Form - page 2");
        setSize(850,800);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(null);
        getContentPane().setBackground(Color.white);

        this.formno = formno;

        addGuiComponents();

    }

    public void addGuiComponents(){

        JLabel AdditionalDetails = UtilityComponents.getLAbelContent(
                "Page 2: Additional Details",
                290,
                60,
                400,
                30,
                "Raloway",
                Font.BOLD,
                22
        );

        JLabel religion = UtilityComponents.getLAbelContent(
                "Religion:",
                100,
                140,
                100,
                30,
                "Raloway",
                Font.BOLD,
                20
        );
        String religianVal[] = {"Hindu","Muslim","Sikh","Christian","Other"};
        religionBox = UtilityComponents.getComboBox(religianVal,300,140,400,30);

        JLabel categary = UtilityComponents.getLAbelContent(
                "Category:",
                100,
                190,
                200,
                30,
                "Raloway",
                Font.BOLD,
                20
        );
        String categoryVal[] = {"General","OBC","SC","ST","Other"};
        categoryBox = UtilityComponents.getComboBox(categoryVal,300,190,400,30);

        JLabel income = UtilityComponents.getLAbelContent(
                "Income:",
                100,
                240,
                200,
                30,
                "Raloway",
                Font.BOLD,
                20
        );
        String incomeVal[] = {"Null","< 1,50,000","< 2,50,000","< 5,00,000","Upto 10,00,000"};
        incomeBox = UtilityComponents.getComboBox(incomeVal,300,240,400,30);


        JLabel education = UtilityComponents.getLAbelContent(
                "Educational",
                100,
                290,
                200,
                30,
                "Raloway",
                Font.BOLD,
                20
        );
//        String educationVal[] = {"General","Obc"};
//        educationBox = UtilityComponents.getComboBox(educationVal,300,290,400,30);

        JLabel qualification = UtilityComponents.getLAbelContent(
                "Qualification:",
                100,
                340,
                200,
                15,
                "Raloway",
                Font.BOLD,
                20
        );
        String qualificationVal[] = {"Non Graduation","Graduation","Post Graduation","Doctrate","Others"};
        qualificationBox = UtilityComponents.getComboBox(qualificationVal,300,315,400,30);

        JLabel occupation = UtilityComponents.getLAbelContent(
                "Occupation:",
                100,
                390,
                200,
                30,
                "Raloway",
                Font.BOLD,
                20
        );

        String occupationVal[] = {"Salaried","Self Employeed","Bussiness","Student","Retired","Other"};
        occupationBox = UtilityComponents.getComboBox(occupationVal,300,390,400,30);

        JLabel panLabel = UtilityComponents.getLAbelContent(
                "Pan Number:",
                100,
                440,
                200,
                30,
                "Raloway",
                Font.BOLD,
                20
        );
        panNumberTextField = UtilityComponents.getTextArea(300,440,400,30);

        JLabel aatharLabel = UtilityComponents.getLAbelContent(
                "Aadhaar Number:",
                100,
                490,
                200,
                30,
                "Raloway",
                Font.BOLD,
                20
        );
        AadharNumberTextField = UtilityComponents.getTextArea(300,490,400,30);

        JLabel seniorCitizen = UtilityComponents.getLAbelContent(
                "Senior Citizen:",
                100,
                540,
                200,
                30,
                "Raloway",
                Font.BOLD,
                20
        );

        sYes = UtilityComponents.getRadioButton("Yes",350,540,100,30);
        sNo = UtilityComponents.getRadioButton("No",500,540,100,30);

        seniorGroup = new ButtonGroup();
        seniorGroup.add(sYes);
        seniorGroup.add(sNo);

        JLabel existingAccount = UtilityComponents.getLAbelContent(
                "Existing Account:",
                100,
                590,
                200,
                30,
                "Raloway",
                Font.BOLD,
                20
        );

        eYes = UtilityComponents.getRadioButton("Yes",350,590,100,30);
        eNo = UtilityComponents.getRadioButton("No",500,590,100,30);

        AccountGroup = new ButtonGroup();
        AccountGroup.add(eYes);
        AccountGroup.add(eNo);


        nextButton = UtilityComponents.getButton("Next",600,660,100,30,Color.BLACK,Color.WHITE);
        nextButton.addActionListener(this);


        add(AdditionalDetails);
        add(religion);
        add(categary);
        add(income);
        add(education);
        add(qualification);
        add(occupation);
        add(panLabel);
        add(aatharLabel);
        add(seniorCitizen);
        add(existingAccount);
        add(religionBox);
        add(categoryBox);
        add(incomeBox);
        add(qualificationBox);
        add(occupationBox);
        add(nextButton);
        add(panNumberTextField);
        add(AadharNumberTextField);
        add(sYes);
        add(sNo);
        add(eYes);
        add(eNo);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String religion  =(String) religionBox.getSelectedItem();
        String category = (String) categoryBox.getSelectedItem();
        String incom = (String) incomeBox.getSelectedItem();
        String qualification = (String) qualificationBox.getSelectedItem();
        String occupation = (String) occupationBox.getSelectedItem();
        String panNo = panNumberTextField.getText();
        String aadharNo = AadharNumberTextField.getText();

        String seniorcitizen = null;
        if (sYes.isSelected())
        {
            seniorcitizen = "Yes";
        }
        else if (sNo.isSelected())
        {
            seniorcitizen = "No";
        }


        String exixtingAccount = null;
        if (eYes.isSelected())
        {
            exixtingAccount = "Yes";
        } else if (eNo.isSelected()) {
            exixtingAccount = "No";
        }


        try {
                Conn c = new Conn();
                String query = "INSERT INTO signuptwo VALUES('" + formno + "', '" + religion + "', '" + category + "', '" +
                        incom + "', '" + qualification + "', '" + occupation + "', '" + panNo + "', '" + aadharNo + "', '" +
                        seniorcitizen + "', '" + exixtingAccount + "')";
                c.s.executeUpdate(query);

                setVisible(false);
                new signupThree(formno).setVisible(true);
        } catch (Exception ex) {
            System.out.println(e);
        }
    }


}
