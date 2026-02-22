import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.*;
import java.util.stream.Collectors;

public class Task1 {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        //Task1
        List<Integer> nums = List.of(3, 10, 15, 20, 7, 8);
        List<Integer> result1 = nums.stream().filter( n -> n%2 != 0).map(n -> n*3).sorted().toList();
        System.out.println("Task1 : " +result1);

        //Task2
        List<String> names = List.of("Ali", "Aysel", "Murad", "Nigar", "Amin");
        Map<Character, Long> result2 = names.stream().collect(Collectors.groupingBy(n -> n.charAt(0), Collectors.counting()));
        System.out.println("Task2 : " +result2);

        //task3
        ExecutorService executor = Executors.newFixedThreadPool(3);
        List<Future<Integer>> futures = new ArrayList<>();
        for (int i = 1; i <= 5; i++) {
            int n = i;
            Callable<Integer> tasks = ()-> n*n;
            Future<Integer>future= executor.submit(tasks);
            futures.add(future);
        }

        for (Future<Integer> future : futures) {
            System.out.println("Task3 : " + future.get());
        }
        executor.shutdown();

        //task4
        List<Integer> numbers = List.of(1, 2, 3, 4, 5);
        List<Integer> result4 = numbers.stream().filter(n -> n%2==0).map(n -> n*2).toList();
        System.out.println("Task4 : " + result4);

        //task5
        List<Integer> numbers1 = List.of(1,2,3,4,5,6);
        ExecutorService executor1 = Executors.newFixedThreadPool(3);
        List<Future<Long>> futures1 = new ArrayList<>();
        for (int num : numbers1) {
            Callable<Long> tasks = ()-> factorial(num);
            futures1.add(executor1.submit(tasks));
        }
         List<Long> result5 = new ArrayList<>();
        for (Future<Long> future : futures1) {
            result5.add(future.get());
        }

        System.out.println("Task5 sum: "+ result5.stream().mapToLong(Long::longValue).sum());

    }

    public static long factorial(int n){
        long result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }
}
