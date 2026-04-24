import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class RegistrationSystem {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== STUDENT REGISTRATION ===");

        System.out.print("Enter Name: ");
        String name = input.nextLine();

        System.out.print("Enter Email: ");
        String email = input.nextLine();

        System.out.print("Enter Registration Number: ");
        String regNo = input.nextLine();

        Student student = new Student(name, email, regNo);

        try {
            FileWriter writer = new FileWriter("students.txt", true);
            writer.write(student.toFileString() + "\n");
            writer.close();

            System.out.println("Registration saved successfully!");
        } catch (IOException e) {
            System.out.println("Error saving data.");
        }

        input.close();
    }
}