package generics.set.users.application;

import generics.set.users.entities.LogEntry;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.Instant;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Program {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter file full path: ");
        String path = sc.nextLine();

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {

            Set<LogEntry> logEntries = new HashSet<>();

            String line = br.readLine();
            while (line != null) {

                String[] split = line.split(" ");
                String username = split[0];
                Instant moment = Instant.parse(split[1]);

                logEntries.add(new LogEntry(username, moment));

                line = br.readLine();

            }
            System.out.println("Total users: " + logEntries.size());

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        sc.close();
    }
}
