package FILEHANDLING;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Task05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            File file = new File("Confidential.txt");
            if (file.createNewFile()) {
                System.out.println("File created.");
            }
            System.out.print("Enter designation (Faculty/Student): ");
            String des = sc.nextLine();
            if (des.equalsIgnoreCase("Faculty")) {
                file.setReadable(true);
                file.setWritable(true);
                file.setExecutable(true);
            } else if (des.equalsIgnoreCase("Student")) {
                file.setReadable(true);
                file.setWritable(false);
                file.setExecutable(false);
            } else {
                System.out.println("Invalid designation.");
                return;
            }
            System.out.println("\nAccess Rights:");
            System.out.println("Readable: " + file.canRead());
            System.out.println("Writable: " + file.canWrite());
            System.out.println("Executable: " + file.canExecute());
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        sc.close();
    }
}