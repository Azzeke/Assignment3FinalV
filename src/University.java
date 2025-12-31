import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class University {
    private String universityName;

    private final List<Course> courses = new ArrayList<>();
    private final List<Professor> professors = new ArrayList<>();
    private final List<Student> students = new ArrayList<>();

    public University(String universityName) {
        setUniversityName(universityName);
    }

    public String getUniversityName() {
        return universityName;
    }

    public void setUniversityName(String universityName) {
        if (universityName == null || universityName.isBlank())
            throw new IllegalArgumentException("universityName cannot be empty");
        this.universityName = universityName;
    }

    public void addCourse(Course course) {
        if (course == null) throw new IllegalArgumentException("course cannot be null");
        courses.add(course);
    }

    public void addProfessor(Professor professor) {
        if (professor == null) throw new IllegalArgumentException("professor cannot be null");
        professors.add(professor);
    }

    public void addStudent(Student student) {
        if (student == null) throw new IllegalArgumentException("student cannot be null");
        students.add(student);
    }

    public void displayInfo() {
        System.out.println("University: " + universityName);
        System.out.println("Courses: " + new ArrayList<>(courses));
        System.out.println("Professors: " + new ArrayList<>(professors));
        System.out.println("Students: " + new ArrayList<>(students));
    }

    public List<Course> searchCoursesByName(String keyword) {
        String k = keyword == null ? "" : keyword.toLowerCase();
        List<Course> result = new ArrayList<>();
        for (Course c : courses) {
            if (c.getCourseName().toLowerCase().contains(k)) result.add(c);
        }
        return result;
    }

    public List<Course> filterCoursesByMinCredits(int minCredits) {
        List<Course> result = new ArrayList<>();
        for (Course c : courses) {
            if (c.getCredits() >= minCredits) result.add(c);
        }
        return result;
    }

    public List<Course> sortCoursesByCreditsDesc() {
        List<Course> copy = new ArrayList<>(courses);
        copy.sort(Comparator.comparingInt(Course::getCredits).reversed());
        return copy;
    }

    public List<Professor> sortProfessorsByNameAsc() {
        List<Professor> copy = new ArrayList<>(professors);
        copy.sort(Comparator.comparing(Professor::getFullName));
        return copy;
    }

    public List<Professor> filterProfessorsByDepartment(String department) {
        String d = department == null ? "" : department.toLowerCase();
        List<Professor> result = new ArrayList<>();
        for (Professor p : professors) {
            if (p.getDepartment().toLowerCase().contains(d)) result.add(p);
        }
        return result;
    }

    public List<Student> filterStudentsByYear(int year) {
        List<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.getYear() == year) result.add(s);
        }
        return result;
    }

    public List<Person> getAllPeopleAsPersons() {
        List<Person> people = new ArrayList<>();
        people.addAll(professors);
        people.addAll(students);
        return people;
    }

    @Override
    public String toString() {
        return "University{name='" + universityName + "', courses=" + courses.size() +
                ", professors=" + professors.size() + ", students=" + students.size() + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof University)) return false;
        University u = (University) o;
        return universityName.equals(u.universityName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(universityName);
    }
}
