import javax.swing.*;
import java.awt.*;

public class UtilityComponents {

    public static JLabel getLAbelContent(String title, int x, int y, int width, int height, String fontName, int fontStyle, int size) {
        JLabel label = new JLabel(title);
        label.setBounds(x, y, width, height);
        label.setFont(new Font(fontName, fontStyle, size));
        return label;
    }

    public static JTextField getTextArea(int x,int y,int width,int height){
        JTextField textField = new JTextField();
        textField.setBounds(x,y,width,height);
        textField.setFont(new Font("Arial",Font.BOLD,14));
        return textField;
    }

    public static JButton getButton(String buttonText,int x,int y,int width,int height,Color backgroundcolor,Color foregroundcolor){
        JButton button = new JButton(buttonText);
        button.setBounds(x,y,width,height);
        button.setBackground(backgroundcolor);
        button.setForeground(foregroundcolor);
        return button;
    }

    public static JPasswordField getPasswordFeild(int x,int y,int width,int height){
        JPasswordField passwordField = new JPasswordField();
        passwordField.setBounds(x,y,width,height);
        passwordField.setFont(new Font("Arial",Font.BOLD,14));
        return passwordField;
    }

    public static JComboBox getComboBox(String values[],int x,int y,int width,int height)
    {
        JComboBox combobox = new JComboBox(values);
        combobox.setBounds(x,y,width,height);
        combobox.setBackground(Color.WHITE);
        return combobox;
    }

    public static JRadioButton getRadioButton(String text,int x,int y,int width,int height){
        JRadioButton radioButton = new JRadioButton(text);
        radioButton.setBounds(x,y,width,height);
        radioButton.setBackground(Color.WHITE);
        radioButton.setFont(new Font("Raleway",Font.BOLD,16));
        return radioButton;
    }

    public static JCheckBox getChexBox(String text,int x,int y, int width,int height)
    {
        JCheckBox checkBox =  new JCheckBox(text);
        checkBox.setBounds(x,y,width,height);
        checkBox.setBackground(Color.WHITE);
        checkBox.setFont(new Font("Raleway",Font.BOLD,16));
        return checkBox;
    }
}
