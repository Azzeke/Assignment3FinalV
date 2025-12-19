public class Professor {
    private String fullName;
    private String department;

    public Professor(String fullName, String department) {
        this.fullName = fullName;
        this.department = department;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String toString() {
        return "Professor: " + fullName + ", Department: " + department;
    }
}
