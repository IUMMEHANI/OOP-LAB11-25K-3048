package FILEHANDLING;
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;
public class Task02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter student name: ");
            String name = sc.nextLine();
            System.out.print("Enter student ID: ");
            String id = sc.nextLine();
            String filePath = System.getProperty("user.home") + "/Downloads/" + name + ".txt";
            File file = new File(filePath);
            System.out.print("Enter PF Theory marks: ");
            int pfTheory = sc.nextInt();

            System.out.print("Enter PF Lab marks: ");
            int pfLab = sc.nextInt();
            sc.nextLine();
            ArrayList<String> courses = new ArrayList<>();
            int totalCredits = 0;
            courses.add("EW");
            totalCredits += 3;
            courses.add("MVC");
            totalCredits += 3;
            courses.add("ICT");
            totalCredits += 3;
            if (pfTheory >= 50 && pfLab >= 50) {
                if (totalCredits + 6 <= 15) {
                    courses.add("OOP Theory");
                    courses.add("OOP Lab");
                    totalCredits += 6;
                }
            } else {
                System.out.println("Cannot register OOP (PF not cleared).");
            }
            if (totalCredits + 3 <= 15) {
                courses.add("Physics");
                totalCredits += 3;
            }
            BufferedWriter writer = new BufferedWriter(new FileWriter(file));

            writer.write("Student Name: " + name);
            writer.newLine();
            writer.write("Student ID: " + id);
            writer.newLine();

            writer.write("Courses Registered:");
            writer.newLine();

            for (String course : courses) {
                writer.write(course);
                writer.newLine();
            }

            writer.write("Total Credit Hours: " + totalCredits);
            writer.newLine();
            writer.close();
            System.out.println("\nData written to file.");
            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;
            System.out.println("\nReading from file:");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("File Error: " + e.getMessage());
        }

        sc.close();
    }
}