package com.aditya;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Streams {
	
	static class Employee {
	    private String department;
	    private String name;
	    private double salary;
	    
		public Employee(String department, String name, double salary) {
			super();
			this.department = department;
			this.name = name;
			this.salary = salary;
		}
		public String getDepartment() {
			return department;
		}
		public void setDepartment(String department) {
			this.department = department;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public double getSalary() {
			return salary;
		}
		public void setSalary(double salary) {
			this.salary = salary;
		}
	}
	public static void main(String[] args) {
		
		// Question -1
		List<String> sentences = List.of(
			    "Java is powerful",
			    "Streams are powerful",
			    "Java streams are useful"
			);
		//👉 Task: Count frequency of each word.
		Map<String,Long> frequencies =   sentences.stream().flatMap(s -> Arrays.stream(s.split(" "))) // java is powerful streams are powerful java streams are useful
																								.collect(Collectors.groupingBy(
																											Function.identity(),Collectors.counting()));
		
		// System.out.println(frequencies);
		
		//Question -2
		List<Employee> employees = List.of(
			    new Employee("IT", "Rahul", 90000),
			    new Employee("IT", "Amit", 120000),
			    new Employee("HR", "Neha", 70000),
			    new Employee("HR", "Priya", 95000),
			    new Employee("IT", "Rohit", 150000)
			);
		
		// 👉 Task: For each department, find the highest paid employee.
		/*
		 *  output: {"IT" -> 150000,"HR" -> 95000}
		 */
//				employees.stream()
//				.collect(Collectors.groupingBy(
//								emp -> emp.getDepartment(),
//								Collectors.collectingAndThen(
//										Collectors.mapping(emp -> emp.getSalary(),Collectors.toList())
//										, list -> list.stream().sorted(Comparator.reverseOrder()).findFirst())));
		
		Map<String, Optional<Employee>> result =
		        employees.stream()
		                 .collect(Collectors.groupingBy(
		                         Employee::getDepartment,
		                         Collectors.maxBy(
		                                 Comparator.comparing(Employee::getSalary)
		                         )
		                 ));
		
		for(Map.Entry<String, Optional<Employee>> entry : result.entrySet()) {
			//System.out.println(entry.getKey() + " " + entry.getValue().get().getSalary());
		}
		
		// Question - 3
		// 👉 Task: For each department, return top 2 highest paid employees.
		Map<String,List<Employee>> result1 =
				employees.stream()
		         .collect(Collectors.groupingBy(
		                 Employee::getDepartment,
		                 Collectors.collectingAndThen(
		                         Collectors.toList(),
		                         list -> list.stream()
		                                     .sorted(Comparator.comparing(Employee::getSalary,
		                                    		 Comparator.reverseOrder()))
		                                     .limit(2)
		                                     .toList()
		                 )
		         ));
		
//		for(Map.Entry<String, List<Employee>> entry : result1.entrySet()) {
//			String dep = entry.getKey();
//			System.out.println("dep : " + dep);
//			for(Employee emp:entry.getValue()) {
//				System.out.println(emp.getSalary() + " ");
//			}
//		}
		
		// Question - 4
		/* 🎯 Task:
			Partition numbers into:
			Even numbers
			Odd numbers */
		List<Integer> numbers = List.of(1,2,3,4,5,6,7,8,9,10);
		Map<Boolean,List<Integer>> partition =
										numbers.stream()
											.collect(Collectors.partitioningBy(
													n -> n%2==0,Collectors.toList()));
		
//		partition.forEach((bool,list) ->{
//			System.out.println(bool);
//			list.forEach(emp -> System.out.print(emp + " "));
//			System.out.println();
//			}
//				);
		
		// Question - 5
		/* 👉 Task:
			For each department:
			Count employees
			Calculate average salary */
		Map<String,Double>	AvgSalPerDep = 
				employees.stream()
					.collect(Collectors.groupingBy(
							Employee::getDepartment,
							Collectors.averagingDouble(Employee::getSalary)));
		
		AvgSalPerDep.forEach((dep,avgSal) -> System.out.println("dep: " + dep + " AverageSalary : " + avgSal));
		
		
		// Question - 6
		/*
		 New Task:
			For each department:
			Calculate total salary
			Calculate average salary
			Count employees 
		 */
		
		
	}
}
