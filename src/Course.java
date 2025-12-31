import java.util.Objects;

public class Course {
    private final String courseCode;
    private String courseName;
    private int credits;

    public Course(String courseCode, String courseName, int credits) {
        if (courseCode == null || courseCode.isBlank())
            throw new IllegalArgumentException("courseCode cannot be empty");
        this.courseCode = courseCode;
        setCourseName(courseName);
        setCredits(credits);
    }

    public String getCourseCode() {
        return courseCode;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        if (courseName == null || courseName.isBlank())
            throw new IllegalArgumentException("courseName cannot be empty");
        this.courseName = courseName;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        if (credits <= 0) throw new IllegalArgumentException("credits must be > 0");
        this.credits = credits;
    }

    @Override
    public String toString() {
        return "Course{code='" + courseCode + "', name='" + courseName + "', credits=" + credits + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Course)) return false;
        Course course = (Course) o;
        return courseCode.equals(course.courseCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(courseCode);
    }
}
