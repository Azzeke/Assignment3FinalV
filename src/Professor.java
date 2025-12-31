import java.util.Objects;

public class Professor extends Person {
    private String department;

    public Professor(String id, String fullName, String department) {
        super(id, fullName);
        setDepartment(department);
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        if (department == null || department.isBlank())
            throw new IllegalArgumentException("department cannot be empty");
        this.department = department;
    }

    @Override
    public String getRole() {
        return "Professor";
    }

    @Override
    public String toString() {
        return "Professor{id='" + getId() + "', fullName='" + getFullName() +
                "', department='" + department + "'}";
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
