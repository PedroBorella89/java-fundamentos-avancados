package functional.stream.application;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Program {
    
    public static void main(String[] args) {
        
        // Criar uma Stream a partir de uma fonte de dados
        List<Integer> list = Arrays.asList(3, 4, 5, 10, 7);
        
        Stream<Integer> st1 = list.stream().map(x -> x * 10);
        System.out.println(Arrays.toString(st1.toArray()));
        
        // Criar uma Stream a partir do Stream.of
        Stream<String> st2 = Stream.of("Maria", "Alex", "Bob");
        System.out.println(Arrays.toString(st2.toArray()));
        
        // Criar uma Stream a partir de uma iteração
        Stream<Integer> st3 = Stream.iterate(0, x -> x + 2);
        System.out.println(Arrays.toString(st3.limit(10).toArray()));
    }
}
