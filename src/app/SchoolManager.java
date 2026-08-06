package randomCode.school.src.app;

import randomCode.school.src.domain.Student;

import java.util.Scanner;

public class SchoolManager {
    public static void main(String[] args) {
        int[] grades = new int[4];
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your name");
        String name = input.nextLine();
        System.out.println("Enter your classroom");
        String classroom = input.nextLine();
        System.out.println("Enter your age");
        int age = input.nextInt();
        System.out.println("Type M for male or F for female");
        char sex = input.next().charAt(0);
        System.out.println("Enter your four grades");
        for (int i = 0; i < grades.length; i++) {
            System.out.print("Grade " + (i + 1) + ": ");
            grades[i] = input.nextInt();
        }
        Student student = new Student(name, age, sex, classroom, grades);

        System.out.println("\n" + student);
        student.printResult();
    }
}
