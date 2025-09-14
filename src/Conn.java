import javax.swing.*;
import java.net.ConnectException;
import java.sql.*;
import java.sql.Connection;
import java.sql.DriverManager;

public class Conn {
    Connection c;
    Statement s;
    Conn(){
        //create connection
        try {
            c = DriverManager.getConnection("jdbc:mysql:///bankmanagementsystem","root","");
            s = c.createStatement();

        } catch (Exception e) {
//            throw new RuntimeException(e);
            System.out.println(e);
        }
    }
}
