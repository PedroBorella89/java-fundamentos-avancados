package generics.hashcodeequals.application;

import generics.hashcodeequals.entities.Client;

public class Program {

    public static void main(String[] args) {

        Client c1 = new Client("Bill", "bill@gmail.com");
        Client c2 = new Client("Joao", "joao@gmail.com");
        Client c3 = new Client("Bill", "bill@gmail.com");

        System.out.println(c1.hashCode());
        System.out.println(c2.hashCode());
        System.out.println(c3.hashCode());
        System.out.println(c1.equals(c2));
        System.out.println(c1.equals(c3));

    }
}
