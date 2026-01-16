import java.sql.*;
import java.util.List;


public class Main {
    public static void main(String[] args) {
        try {
            Connection connection = DriverManager.getConnection("jdbc:postgresql://localhost:5432/OOP_university",
                    "postgres", "9333");

            Statement statement = connection.createStatement();
            String SQL_SELECT_TASKS = "select * from course order by credits desc";
            ResultSet result = statement.executeQuery(SQL_SELECT_TASKS);

            while (result.next()){
                System.out.println(result.getString("course_code") + " " + result.getString("course_name") + result.getInt("credits"));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {

        }
        ;

        University uni = new University("Astana IT University");

        Course course1 = new Course("OOP-101", "Object Oriented Programming", 5);
        Course course2 = new Course("DB-201", "Database Systems", 4);
        Course course3 = new Course("DSA-150", "Data Structures and Algorithms", 6);

        uni.addCourse(course1);
        uni.addCourse(course2);
        uni.addCourse(course3);

        Professor prof1 = new Professor("P-001", "Aibek Nurlanuly", "Computer Science");
        Professor prof2 = new Professor("P-002", "Dana Serikovna", "Information Systems");

        uni.addProfessor(prof1);
        uni.addProfessor(prof2);

        Student student1 = new Student("S-101", "Azamat Tanat", "Software Engineering", 2);
        Student student2 = new Student("S-102", "Amina Bek", "Information Systems", 1);

        uni.addStudent(student1);
        uni.addStudent(student2);

        uni.displayInfo();

        System.out.println("\n--- Searching / Filtering / Sorting ---");
        System.out.println("Search course by 'data': " + uni.searchCoursesByName("data"));
        System.out.println("Filter courses credits >= 5: " + uni.filterCoursesByMinCredits(5));
        System.out.println("Sort courses by credits DESC: " + uni.sortCoursesByCreditsDesc());
        System.out.println("Sort professors by name ASC: " + uni.sortProfessorsByNameAsc());
        System.out.println("Filter professors by department 'Information': " + uni.filterProfessorsByDepartment("Information"));
        System.out.println("Students year = 2: " + uni.filterStudentsByYear(2));

        System.out.println("\n--- Polymorphism (Person list) ---");
        List<Person> people = uni.getAllPeopleAsPersons();
        for (Person person : people) {
            System.out.println(person.getRole() + " -> " + person);
        }

        System.out.println("\n--- equals/hashCode demo ---");
        Course course1CopySameCode = new Course("OOP-101", "OOP (Duplicate Object)", 5);
        System.out.println("course1.equals(course1CopySameCode) = " + course1.equals(course1CopySameCode));
        System.out.println("course1.hashCode() == course1CopySameCode.hashCode() = " +
                (course1.hashCode() == course1CopySameCode.hashCode()));

        System.out.println("\n--- Credits comparison ---");
        if (course1.getCredits() > course2.getCredits()) {
            System.out.println(course1.getCourseName() + " has more credits");
        } else if (course1.getCredits() < course2.getCredits()) {
            System.out.println(course2.getCourseName() + " has more credits");
        } else {
            System.out.println("Both courses have the same credits");
        }
    }
}


