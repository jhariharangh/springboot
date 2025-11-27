package com.example.demo.streams;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static java.util.stream.Collectors.*;

/*
https://github.com/Java-Techie-jt/java8/blob/master/java8/Java8MethodCheatSheet.java
👉forEach(Consumer)
👉filter(Predicate)
👉collect(Collector)
👉map(Function)
👉distinct()
👉flatMap(Function)
👉sorted(Comparator both ASC and DESC)
👉min() & max()
👉GroupBy
👉findFirst()
👉findAny()
👉anyMatch(Predicate)
👉allMatch(Predicate)
👉noneMatch(Predicate)
👉limit(long maxSize)
👉skip(long n)*/
public class StreamCheatSheet {
    public static void main(String[] args) {

        List<Employee> emp = EmployeeDataBase.getAllEmployees();

        //forEach(Consumer)
        //emp.stream().forEach(System.out::println);

        //filter(Predicate) //collect(Collector)
        Map<Integer, String> filter_Collector = emp.stream().
                filter(e -> e.getDept().equals("Finance") && e.getSalary() > 85000).
                collect(Collectors.toMap(Employee::getId, Employee::getName));
        //System.out.println(filter_Collector);

        //map(Function) //distinct()
        List<String> list = emp.stream().map(Employee::getDept).distinct().toList();
        //System.out.println(list);

        Stream<List<String>> listStream = emp.stream()
                .map(e -> e.getProjects().stream()
                        .map(Project::getName)
                        .collect(toList()));
        //System.out.println(listStream.distinct().toList());

        //flatMap(Function)
        Set<String> flatMap = emp.stream()
                .flatMap(e -> e.getProjects().stream())
                .map(Project::getName)
                .collect(Collectors.toSet());

        //flatMap.forEach(System.out::println);

        //sorted(Comparator both ASC and DESC)

        List<Employee> ascSort = emp.stream()
                .sorted(Comparator.comparing(Employee::getSalary))
                .toList();
        //ascSort.forEach(System.out::println);

        List<Employee> descSort = emp.stream()
                .sorted(Comparator.comparing(Employee::getSalary)
                        .reversed())
                .toList();
        //descSort.forEach(System.out::println);

        //min() & max()
        Optional<Employee> max = emp.stream()
                .max(Comparator.comparing(Employee::getSalary));
        if(max.isPresent()){
            //System.out.println(max.get().getSalary());
        }

        Optional<Employee> min = emp.stream()
                .min(Comparator.comparing(Employee::getSalary));
        if(min.isPresent()){
            //System.out.println(min.get().getSalary());
        }
        //GroupBy
        Map<String, List<Employee>> groupBy = emp.stream()
                .collect(
                        groupingBy(Employee::getDept)
                );
        //groupBy.entrySet().forEach(System.out::println);

        Map<String, List<String>> groupBy_Dept_Names = emp.stream()
                .collect(
                        groupingBy(Employee::getDept,
                                mapping(Employee::getName, toList())
                        )
                );
        //groupBy_Dept_Names.entrySet().forEach(System.out::println);

        //PartitioningBy
        Map<Boolean, List<Employee>> partitioningBy = emp.stream()
                .collect(
                        partitioningBy(
                                e -> e.getSalary() > 70000)
                );
        partitioningBy.entrySet().forEach(System.out::println);
    }
}
