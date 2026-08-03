package randomCode.school.src.domain;

import java.util.Arrays;

public class Student extends Person {
    private final String classroom;
    private final int[] grades;

    public void printResult() {
        int score = finalScore();

        System.out.println("Final Score: " + score);
        System.out.println(score >= 75 ? "Student approved" : "Student failed");
    }

    public int finalScore() {
        int finalScore = 0;

        for (int value : grades) {
            finalScore += value;
        }

        return finalScore;
    }

    public boolean approved() {
        return finalScore() >= 75;
    }

    public Student(String name, int age, char sex, String classroom, int[] grades) {
        super(name, age, sex);
        this.classroom = classroom;
        this.grades = grades;
    }

    @Override
    public String toString() {
        return
                super.toString() +
                "classroom: " + classroom + '\n' +
                "grades: " + Arrays.toString(grades);
    }

    public String getClassroom() {
        return classroom;
    }
}
