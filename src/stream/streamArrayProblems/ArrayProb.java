package stream.streamArrayProblems;

import java.util.*;
import java.util.stream.Collectors;

public class ArrayProb {
    public static void main(String[] args) {

        List<Integer> input = List.of(7,6,9,9,9,1,2,0,5,4);

        //1. find the sum of all elements
        int sum = input.stream().mapToInt(Integer::intValue).sum();
        Integer integer = input.stream().reduce((a, b) -> a + b).get();
        System.out.println("Sum of all elements :" + integer);

        //2. find the product of all elements
        Integer product = input.stream().reduce((a, b) -> a * b).get();
        System.out.println("Product of all elements :" + product);

        //3. find the avg of numbers
        double avg = input.stream().mapToInt(Integer::intValue).average().getAsDouble();
        System.out.println("Avg of all elements :" + avg);

        //4.find the max element
        Integer maxElement = input.stream().max(Integer::compare).get();
        System.out.println("Max element : " + maxElement);

        //5.find the min element
        Integer minElement = input.stream().min(Integer::compare).get();
        System.out.println("Min element: " + minElement);

        //6. count the no of elements
        long count = input.stream().count();
        System.out.println("Element count : " + count);

        //7. find the specific the element in
        boolean anyMatch = input.stream().anyMatch(e -> e == 9);
        System.out.println("element 9 is present in inputs : " + anyMatch);

        //8. find the even no
        List<Integer> evenNumber = input.stream().filter(e -> e % 2 == 0).collect(Collectors.toList());
        System.out.println("Event number : " + evenNumber);

        //9. find the odd no
        List<Integer> oddNumber = input.stream().filter(e -> e % 2 != 0).collect(Collectors.toList());
        System.out.println("Odd number : " + oddNumber);

        //10. calculate the squre of each element
        List<Integer> squer = input.stream().map(n -> n * n).collect(Collectors.toList());
        System.out.println("Squer of each elemt : " + squer);

        //11. find the unique element
        List<Integer> unique = input.stream().distinct().collect(Collectors.toList());
        System.out.println("Unique elements : " + unique);

        //12. sort element assending
        List<Integer> assendingSort = input.stream().sorted().collect(Collectors.toList());
        System.out.println("Assending order sort : " + assendingSort);

        //13. sort element desc
        List<Integer> descendingOrder = input.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        System.out.println("Descending order sort : " + descendingOrder);

        //14.find the 2nd heighest element
        Integer ndHighest = input.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
        System.out.println("2nd heighest element :" + ndHighest);

        //15. Find even,odd in single stream
        Map<Boolean, List<Integer>> oddEvenList = input.stream().collect(Collectors.partitioningBy(e -> e % 2 == 0));
        System.out.println("Even : " + oddEvenList.get(true));
        System.out.println("Odd : " + oddEvenList.get(false));



    }
}
