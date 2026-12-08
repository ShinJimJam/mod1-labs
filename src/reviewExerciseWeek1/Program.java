package reviewExerciseWeek1;

import java.util.ArrayList;

public class Program {

    public static void main(String[] args) {

        // Create students
        Student student1 = new Student(
                "James", "james@email.com", "S001");

        Student student2 = new Student(
                "Sarah", "sarah@email.com", "S002");

        Student student3 = new Student(
                "Alex", "alex@email.com", "S003");

        // Create courses
        Course java = new Course("Java Programming");
        Course web = new Course("Web Development");

        // Store courses in an ArrayList
        ArrayList<Course> courses = new ArrayList<>();

        courses.add(java);
        courses.add(web);

        // Enrol students onto courses
        java.addStudent(student1, 85);
        java.addStudent(student2, 72);
        java.addStudent(student3, 91);

        web.addStudent(student1, 78);
        web.addStudent(student3, 88);

        // Print all courses and their students
        for (Course course : courses) {
            course.printStudentList();
        }
    }
}