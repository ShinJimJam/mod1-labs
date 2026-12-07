package lab12;

import java.io.*;
import com.google.gson.Gson;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Program {

    public static void main(String[] args) throws IOException {

        Gson gson = new Gson();

        String fileName = "src/lab12/customers.json";

        String content = new String(Files.readAllBytes(Paths.get(fileName)));

        Customer[] customers = gson.fromJson(content, Customer[].class);

        System.out.println(customers[0].CustomerID);

        String[] courses = readCSV("src/lab12/course.txt");
        String[] trainers = readCSV("src/lab12/trainer.txt");

        System.out.println("Courses: " + courses.length);
        System.out.println("Trainers: " + trainers.length);

        String coursesLine = String.join(",", courses);
        String trainersLine = String.join(",", trainers);

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter("src/lab12/trainersAndCourses.txt", true))) {

            writer.write(coursesLine);
            writer.write("\n");
            writer.write(trainersLine);
        }

        int[] nos = {1, 3, 5, 7, 9};
        String res = gson.toJson(nos);
        System.out.println(res);

        String[] names = {"Bob", "Fred", "Wilma"};
        res = gson.toJson(names);
        System.out.println(res);

        Student[] students = {
                new Student("Bob", 21),
                new Student("Fred", 32),
                new Student("Wilma", 26)
        };
        res = gson.toJson(students);
        System.out.println(res);
    }

    private static String[] readCSV(String inFile) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(inFile));

        String line = reader.readLine();

        reader.close();

        return line.split(",");
    }
}
