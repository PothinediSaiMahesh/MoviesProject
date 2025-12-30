package com.example.interview.programms;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Streams {

	public static void main(String[] args) {
		
		List<Integer>  list = Arrays.asList(1212,12,34,56,7,8,7,6,5,5,4,4,3,3);
		
		Map<Integer,Double> map = new HashMap<>();
		map.put(1, 50.0);
		map.put(2, 150.0);
		map.put(3, 550.0);
		map.put(4, 210.0);
		map.put(5, 40.0);
		
		list.stream()
		.filter(n -> n%2==0)
		.forEach(System.out::println);
		
		System.out.println("************************************************************");
		
		list.stream()
		.map(n-> n*2)
		.forEach(System.out::println);
		System.out.println("************************************************************");
		
		
		list.stream()
		.sorted()
		.forEach(System.out::println);
		
		System.out.println("************************************************************");
		list.stream()
		.distinct()
		.forEach(System.out::println);
		
		
		System.out.println("************************************************************");
		
		
		list.stream()
		.sorted(Comparator.reverseOrder())
		.toList();
		
		System.out.println("************************************************************");
		
		
		list.stream()
		.sorted((a,b)->b-a)
	    .forEach(System.out::println);
		
		System.out.println("************************************************************");
		
		
		List<Integer> even  =list.stream()
		.filter(n->n%2==0)
		.collect(Collectors.toList());
		
		System.out.println(even);
		System.out.println("************************************************************");
		
		
		 long sum = list.stream()
		.reduce(0, Integer::sum);
		 System.out.println(sum);
		 System.out.println("************************************************************");
		 
		 
		 list.stream()
		 .limit(4)
		 .forEach(System.out::println);
		 System.out.println("************************************************************");
		 
		 
		map.entrySet().stream()
		.filter(e -> e.getValue()<50)
		.forEach(System.out::println);
		 
		 
		 
	}

}
