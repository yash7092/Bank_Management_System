import java.sql.ResultSet;

public class TestDB {
    public static void main(String[] args) {
        Conn conn = new Conn();
        try {
            ResultSet rs = conn.s.executeQuery("SHOW TABLES");
            while (rs.next()) {
                System.out.println(rs.getString(1));
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}