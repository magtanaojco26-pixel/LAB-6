import java.util.Scanner;
import java.nio.file.*;
import java.io.IOException;

public class num1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        System.out.println("Hi nice to meet you " + name + "! You are " + age + " years old.");

        // Example using NIO to write greeting to a file
        String message = "User: " + name + ", Age: " + age;
        try {
            Files.write(Paths.get("user_info.txt"), message.getBytes());
            System.out.println("Saved to user_info.txt");
        } catch (IOException e) {
            System.out.println("Error writing file.");
        }
    }
}
