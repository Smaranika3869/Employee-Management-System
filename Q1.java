package week3Project;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Q1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> marks = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter marks of student " + (i + 1) + ": ");
            marks.add(sc.nextInt());
        }

        System.out.println("\nMarks: " + marks);

        int highest = Collections.max(marks);
        int lowest = Collections.min(marks);

        int sum = 0;
        for (int mark : marks) {
            sum += mark;
        }

        double average = (double) sum / n;

        System.out.println("Highest Marks : " + highest);
        System.out.println("Lowest Marks  : " + lowest);
        System.out.println("Average Marks : " + average);

        sc.close();
    }
}
