package com.example.interview.employee;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class Main {

	public static void main(String[] args) {
		
		List<Employee> list = Arrays.asList(
				new Employee(1, "sai", 300000.0, "IT"),
				new Employee(2, "saimahesh pothineedi", 100000.0, "HR"),
				new Employee(3, "SaiMahesh Pothinedi", 200000.0, "IT"),
				new Employee(4, "pothineedi", 1000.0, "HR"),
				new Employee(5, "Manoj", 70000.0, "BPO"),
				new Employee(6, "Lahari", 40000.0, "IT"),
				new Employee(7, "SaiMahesh Pothinedi", 200000.0, "NonIT"),
				new Employee(8, "Sai Mahesh Pothinedi", 200000.0, "BPO"),
				new Employee(9, "Ashok", 78000.0, "NonIT"),
				new Employee(10, "Ashok", 150000.0, "IT")
				);
		System.out.println("Group ByDepartment");
		//Grouping by Department
		Map<String, List<Employee>> result = list.stream()
				.collect(Collectors.groupingBy(Employee::getDept));
		System.out.println(result);
System.out.println("-----------------------------------------------------------------------------------------------------");
		
		System.out.println("Highest Salary");
		//Highest Salary
		Employee hsal  = list.stream()
		.max(Comparator.comparing(Employee::getSalary))
		.get();
		
System.out.println(hsal);
		System.out.println("---------------------------------------------------------------------------------------------");
		//Less Salary
		
		System.out.println("Lowest Salary");
		Employee lowsal = list.stream()
	    .min(Comparator.comparing(Employee::getSalary))
	    .get();
		
		System.out.println(lowsal);
System.out.println("------------------------------------------------------------------------------------------------------");
		//sort employees salary by descending order

		System.out.println("Sorting in Descending Order");
		List<Employee> dec = list.stream()
		.sorted(Comparator.comparing(Employee::getSalary).reversed())
		.toList();
		System.out.println(dec);
System.out.println("------------------------------------------------------------------------------------------------------");
		//Ascending Order

		System.out.println("Ascending Order");
		List<Employee> asc = list.stream()
		.sorted(Comparator.comparing(Employee::getSalary))
		.toList();
		System.out.println(asc);
System.out.println("------------------------------------------------------------------------------------------------------");
		//Find Highest Salary department wise

		System.out.println("High Salary Department Wise");
		Map<String,Optional<Employee>> highsal  = list.stream()
        .collect(Collectors.groupingBy(Employee::getDept,Collectors.maxBy(Comparator.comparing(Employee::getSalary))));
		
		System.out.println(highsal);
System.out.println("------------------------------------------------------------------------------------------------------");
		//Find Lowest Salary Department wise

	   System.out.println("Lowest Salary Department Wise");	
	   Map<String,Optional<Employee>> low = list.stream()
	  .collect(Collectors.groupingBy(Employee::getDept,Collectors.minBy(Comparator.comparing(Employee::getSalary))));		
	  System.out.println(low);	
System.out.println("------------------------------------------------------------------------------------------------------");
	  //Highest Salary Along with EmployeeName

	   System.out.println("Highest Salary Department Wise Names");
	  Map<String,String> result1 = list.stream()
	 .collect(Collectors.groupingBy(Employee::getDept,Collectors.collectingAndThen(Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary)), emp-> emp.get().getName())));
	  System.out.println(result1);
System.out.println("------------------------------------------------------------------------------------------------------");
	  //Highest salary department wise

	  System.out.println("Highest Salary Department Wise");
	  Map<String,Employee> result2 = list.stream()
	  .collect(Collectors.groupingBy(Employee::getDept,Collectors.collectingAndThen(Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary)), Optional::get)));	  
	  System.out.println(result2);
System.out.println("-------------------------------------------------------------------------------------------------------");
	  //Average Salary Per Department 

     System.out.println("Average Salary Departmetn Wise");
     
     Map<String,Double> avg = list.stream()
    .collect(Collectors.groupingBy(Employee::getDept,Collectors.averagingDouble(Employee::getSalary)));
    System.out.println(avg);
System.out.println("-------------------------------------------------------------------------------------------------------");
	 //Count Employees per department
    System.out.println("Count Employees Per Department");
	Map<String,Long> count = list.stream()
	.collect(Collectors.groupingBy(Employee::getDept,Collectors.counting()));
	System.out.println(count);
	System.out.println("-------------------------------------------------------------------------------------------------------");	 
	 //Top 3 Highest salary
     System.out.println("Top 3 Highest Salary Employees");
     List<Employee> list1 = list.stream()
     .sorted(Comparator.comparing(Employee::getSalary).reversed())
     .limit(3)
     .toList();
     System.out.println(list1);
     System.out.println("-------------------------------------------------------------------------------------------------------");	 
	//SecondHighest Salary
     System.out.println("Second HIghest Salary");
       Employee second =   list.stream()
          .sorted(Comparator.comparing(Employee::getSalary).reversed())
          .skip(1)
          .findFirst().get();
          System.out.println(second);
System.out.println("-------------------------------------------------------------------------------------------------------");
	    System.out.println("Name of Employees");
          List<String> list3=list.stream()
               .map(Employee::getName)
                .toList();
        System.out.println(list3);
System.out.println("-------------------------------------------------------------------------------------------------------");

	}
}