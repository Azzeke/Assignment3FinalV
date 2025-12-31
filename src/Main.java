public class Main {
    public static void main(String[] args) {

        Course course1 = new Course("Object Oriented Programming", 5);
        Course course2 = new Course("Database Systems", 4);

        Professor prof1 = new Professor("Aibek Nurlanuly", "Computer Science");
        Professor prof2 = new Professor("Dana Serikovna", "Information Systems");

        University uni1 = new University("Astana IT University", prof1, course1);
        University uni2 = new University("Astana IT University", prof2, course2);

        uni1.displayInfo();
        System.out.println("----------------------");
        uni2.displayInfo();


        System.out.println("\nCourse comparison:");
        if (course1.getCredits() > course2.getCredits()) {
            System.out.println(course1.getCourseName() + " has more credits");
        } else {
            System.out.println(course2.getCourseName() + " has more credits");
        }
    }
}
