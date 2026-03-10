import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;

public class StudentDao {

    public void addStudent(Student s) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO students(name,course,email,phone) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, s.name);
            ps.setString(2, s.course);
            ps.setString(3, s.email);
            ps.setString(4, s.phone);

            ps.executeUpdate();

            System.out.println("Student Added Successfully");

        } catch (Exception e) {

            System.out.println(e);

        }

    }

    public void viewStudents() {

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM students";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id") + " " +
                                rs.getString("name") + " " +
                                rs.getString("course") + " " +
                                rs.getString("email") + " " +
                                rs.getString("phone"));

            }

        } catch (Exception e) {

            System.out.println(e);

        }

    }

    public void deleteStudent(int id) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "DELETE FROM students WHERE id=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Student Deleted Successfully");

        } catch (Exception e) {

            System.out.println(e);

        }

    }

    public void updateStudent(int id, String name, String course, String email, String phone) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "UPDATE students SET name=?, course=?, email=?, phone=? WHERE id=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, name);
            ps.setString(2, course);
            ps.setString(3, email);
            ps.setString(4, phone);
            ps.setInt(5, id);

            ps.executeUpdate();

            System.out.println("Student Updated Successfully");

        } catch (Exception e) {

            System.out.println(e);

        }

    }
}