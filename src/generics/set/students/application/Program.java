package generics.set.students.application;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Program {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Set<Integer> students = new HashSet<>();

        System.out.print("How many students for course A? ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.print("Student #" + i + ": ");
            students.add(sc.nextInt());
        }

        System.out.println();
        System.out.print("How many students for course B? ");
        n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.print("Student #" + i + ": ");
            students.add(sc.nextInt());
        }

        System.out.println();
        System.out.print("How many students for course C? ");
        n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.print("Student #" + i + ": ");
            students.add(sc.nextInt());
        }

        System.out.println();
        System.out.println("Total students: " + students.size());

        sc.close();
    }
}
