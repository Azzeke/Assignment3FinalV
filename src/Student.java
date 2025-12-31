import java.util.Objects;

public class Student extends Person {
    private String major;
    private int year;

    public Student(String id, String fullName, String major, int year) {
        super(id, fullName);
        setMajor(major);
        setYear(year);
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        if (major == null || major.isBlank())
            throw new IllegalArgumentException("major cannot be empty");
        this.major = major;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        if (year < 1 || year > 6)
            throw new IllegalArgumentException("year must be between 1 and 6");
        this.year = year;
    }

    @Override
    public String getRole() {
        return "Student";
    }

    @Override
    public String toString() {
        return "Student{id='" + getId() + "', fullName='" + getFullName() +
                "', major='" + major + "', year=" + year + "}";
    }

    @Override
    public boolean equals(Object o) {
        return super.equals(o);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId());
    }
}
