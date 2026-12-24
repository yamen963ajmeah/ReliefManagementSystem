import java.util.List;
import java.util.LinkedList;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    static void Fun4(int n){
        if (n == 0)
            return;
        Fun4(n / 2);
        System.out.println(n % 2);}

    public static void main(String[] args) {
        /*List<String> lines = List.of("cat and dog", "dog and bird", "cat and fish");
        long countNotsame = lines.stream()
                .flatMap(line -> List.of(line.split(" ")).stream())
                .distinct()
                .count();
        System.out.println("COUNT THE WORDS NOT SAME : ");
        System.out.println(countNotsame);


        Map<String, Long> freq = lines.stream()
                .flatMap(line -> List.of(line.split(" ")).stream())
                .collect(Collectors.groupingBy(w -> w, Collectors.counting()));
        freq.keySet().stream()
                .sorted()
                .forEach(w -> System.out.println(w + " : " + freq.get(w)));


        String repeated = freq.keySet().stream()
                .filter(w -> freq.get(w) > 1)
                .sorted()
                .collect(Collectors.joining(" , "));
        System.out.println(repeated);*/
Fun4(5);




}}