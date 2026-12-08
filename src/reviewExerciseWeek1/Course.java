package reviewExerciseWeek1;

import java.util.HashMap;
import java.util.Map;

public class Course {

    private String courseName;
    private HashMap<Student, Integer> students = new HashMap<>();

    public Course(String courseName) {
        this.courseName = courseName;
    }

    public void addStudent(Student s, int grade) {

        if (grade < 0 || grade > 100) {
            System.out.println("Invalid grade for " + s.getDetails());
            return;
        }

        if (students.containsKey(s)) {
            System.out.println(s.getDetails() + " is already enrolled.");
            return;
        }

        students.put(s, grade);
    }

    public void removeStudent(Student s) {
        students.remove(s);
    }

    public void printStudentList() {

        System.out.println("\nCourse: " + courseName);
        System.out.println("----------------------------");

        for (Map.Entry<Student, Integer> entry : students.entrySet()) {

            Student student = entry.getKey();
            int grade = entry.getValue();

            System.out.println(
                    student.getDetails()
                            + " | Grade: " + grade
                            + " | Result: " + getGradeClassification(grade)
            );
        }
    }
    private Grade getGradeClassification(int grade) {

        if (grade < 60) {
            return Grade.FAIL;
        } else if (grade < 80) {
            return Grade.PASS;
        } else if (grade < 86) {
            return Grade.MERIT;
        } else {
            return Grade.DISTINCTION;
        }
    }

}
