package JavaPackage;
import java.sql.*;
public class Crude_Operations {

	public static void main(String[] args) {		

        try (
            Connection c = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/mydb", "root", ""
            );
            Statement s = c.createStatement()
        ) 
        {

            s.execute("INSERT INTO students(name, age) VALUES('Rohit', 22)");
            s.execute("SELECT * FROM students");
            s.execute("UPDATE students SET age=25 WHERE id=1");
            s.execute("DELETE FROM students WHERE id=2");

        } catch (Exception e)
        {
            e.printStackTrace();
        }
	}

}
