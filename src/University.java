public class University {
    private String universityName;
    private Professor professor;
    private Course course;

    public University(String universityName, Professor professor, Course course) {
        this.universityName = universityName;
        this.professor = professor;
        this.course = course;
    }

    public String getUniversityName() {
        return universityName;
    }

    public void setUniversityName(String universityName) {
        this.universityName = universityName;
    }

    public Professor getProfessor() {
        return professor;
    }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public void displayInfo() {
        System.out.println("University: " + universityName);
        System.out.println(professor);
        System.out.println(course);
    }
}
