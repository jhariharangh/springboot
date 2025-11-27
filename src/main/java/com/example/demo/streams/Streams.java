package com.example.demo.streams;

import com.example.demo.model.Transaction;
import jakarta.persistence.criteria.CriteriaBuilder;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Streams {
    static List<Transaction> transactions = Arrays.asList(
            new Transaction(1, 100, "GROCERY"),
            new Transaction(3, 80, "GROCERY"),
            new Transaction(6, 120, "GROCERY"),
            new Transaction(9, 120, "GROCERY"),
            new Transaction(7, 40, "ELECTRONICS"),
            new Transaction(10, 50, "GROCERY")
    );
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 3, 4, 4, 5, 6);
        List<Integer> squares = numbers.stream().filter(e -> e > 3).map(e -> e * e).distinct().skip(2).collect(Collectors.toList());
        System.out.println(squares);
        List<String> fruits = Arrays.asList("apple", "banana", "cherry", "date", "elderberry");
        List<String> filterSort = fruits.stream().filter( f -> f.length() > 5).map(String::toUpperCase).sorted().toList();
        System.out.println(filterSort);
        List<Integer> numbers1 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        long sum = numbers1.parallelStream().filter( n -> n % 2 == 0).mapToInt(Integer::intValue).sum();
        System.out.println(sum);
        List<Transaction> groceries = transactions.stream().filter( t -> t.getType().equals("GROCERY")).collect(Collectors.toList());
        System.out.println(groceries);
        Map<Integer, Transaction> filteredGroceries = groceries.stream().filter(g -> g.getValue() > 50).collect(Collectors.toMap( Transaction::getId, transaction -> transaction));
        System.out.println(filteredGroceries);
        List<Transaction> reversedGroceries = filteredGroceries.entrySet().stream().sorted(Map.Entry.<Integer, Transaction>comparingByValue(Comparator.comparing(Transaction::getValue)).reversed()).map(Map.Entry::getValue).collect(Collectors.toList());
        System.out.println(reversedGroceries);
    }
}