public class Main {

    public static void main(String[] args) {

        Student s = new Student(0, "Somesh", "BCA", "somesh@gmail.com", "9876543210");

        StudentDao dao = new StudentDao();

        dao.addStudent(s);
        dao.viewStudents();
        dao.deleteStudent(5);
        dao.updateStudent(1, "Riya Sharma", "B.Pharma", "somesh@gmail.com", "9999999999");

    }
}