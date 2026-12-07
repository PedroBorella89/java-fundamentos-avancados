package generics.set.basics;

import java.util.*;

public class Program {

    public static void main(String[] args) {

        //HashSet - mais rápido e não ordenado
        Set<String> set1 = new HashSet<>();

        System.out.println("===== HashSet =====");
        set1.add("Iphone");
        set1.add("Tablet");
        set1.add("Notebook");
        set1.add("Television");
        set1.add("Keyboard");

        System.out.println(set1.contains("Tablet"));
        set1.removeIf(x -> x.charAt(0) == 'T');

        for(String s : set1){
            System.out.println(s);
        }

        //TreeSet - mais lento e ordenado
        System.out.println();
        Set<String> set2 = new TreeSet<>();

        System.out.println("===== TreeSet =====");
        set2.add("Iphone");
        set2.add("Tablet");
        set2.add("Notebook");
        set2.add("Television");
        set2.add("Keyboard");

        set2.remove("Tablet");

        for(String s : set2){
            System.out.println(s);
        }

        //LinkedHashSet - intermediário e elementos na ordem em que são adicionados
        System.out.println();
        Set<String> set3 = new LinkedHashSet<>();

        System.out.println("===== LinkedHashSet =====");
        set3.add("Iphone");
        set3.add("Tablet");
        set3.add("Notebook");
        set3.add("Television");
        set3.add("Keyboard");

        set3.removeIf(x -> x.length() >= 7);

        for(String s : set3){
            System.out.println(s);
        }

        //Testes
        Set<Integer> a = new TreeSet<>(Arrays.asList(0,2,4,5,6,8,10));
        Set<Integer> b = new TreeSet<>(Arrays.asList(5,6,7,8,9,10));

        //union
        System.out.println();
        System.out.println("===== Union =====");
        Set<Integer> c = new TreeSet<>(a);
        c.addAll(b);
        System.out.println(c);

        //intersection
        System.out.println();
        System.out.println("===== Intersection =====");
        Set<Integer> d = new TreeSet<>(a);
        d.retainAll(b);
        System.out.println(d);

        //difference
        System.out.println();
        System.out.println("===== Difference =====");
        Set<Integer> e = new TreeSet<>(a);
        e.removeAll(b);
        System.out.println(e);
    }
}
