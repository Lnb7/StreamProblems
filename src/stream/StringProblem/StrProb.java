package stream.StringProblem;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class StrProb {
    public static void main(String[] args) {

        List<String> words = List.of("hello", "world");
        List<String> upperCase = words.stream().map(String::toUpperCase).collect(Collectors.toList());

        List<String> fruits = List.of("banana", "apple", "cherry");
        List<String> sortedWords = fruits.stream().sorted().collect(Collectors.toList());
        System.out.println("Sort word : " + sortedWords);

        List<String> sortedByLength = fruits.stream().sorted(Comparator.comparingInt(String::length)).collect(Collectors.toList());
        System.out.println("Sort word by length : " + sortedByLength);

        String longestWord = fruits.stream().max(Comparator.comparingInt(String::length)).orElse("");
        System.out.println("Longest word : " + longestWord);

        String shortWord = fruits.stream().min(Comparator.comparingInt(String::length).reversed()).orElse("");

    }
}
