package com.aditya;

import java.util.Arrays;
import java.util.Comparator;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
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
		
		//AvgSalPerDep.forEach((dep,avgSal) -> System.out.println("dep: " + dep + " AverageSalary : " + avgSal));
		
		
		// Question - 6
		/*
		 New Task:
			For each department:
			Calculate total salary
			Calculate average salary
			Count employees 
		 */
		Map<String, DoubleSummaryStatistics> Object =	employees.stream()
									.collect(Collectors.groupingBy(
											Employee::getDepartment,
											Collectors.summarizingDouble(
													Employee::getSalary)
											)
										);
//		for(Map.Entry<String, DoubleSummaryStatistics> entry: Object.entrySet()) {
//			System.out.println(entry.getKey() + " Count: " + entry.getValue().getCount());
//			System.out.println(entry.getKey() + " Average: " + entry.getValue().getAverage());
//			System.out.println(entry.getKey() + " Max: " + entry.getValue().getMax());
//			System.out.println(entry.getKey() + " Min: " + entry.getValue().getMin());
//			System.out.println(entry.getKey() + " Sum: " + entry.getValue().getSum());
//		}
		
		//Question - 7
		/* 🎯 Task :   For each department:
									Include ONLY employees earning more than 100000
									Return only their names
									Return type: Map<String, List<String>>
		 */
		Map<String,List<String>> empList = employees.stream()
											.collect(Collectors.groupingBy(
													Employee::getDepartment,
													Collectors.collectingAndThen(
															Collectors.toList(),
															list -> list.stream()
															.filter(emp -> emp.getSalary()>100000)
															.map(Employee::getName).collect(Collectors.toList()))));
//		for(Map.Entry<String, List<String>> entry : empList.entrySet()) {
//			System.out.println(entry.getKey() +  " " + entry.getValue());
//		}
		
		// Question - 8
		/*👉 Task:
					For each department:
					Return the second highest paid employee.
					Return type: Map<String, Optional<Employee>>
		 */
		Map<String,Optional<Employee>> empList1 =
				employees.stream()
					.collect(Collectors.groupingBy(
							Employee::getDepartment,
							Collectors.collectingAndThen(
									Collectors.toList(),
									list -> list.stream()
									.sorted(Comparator.comparing(
											Employee::getSalary)
											.reversed())
									.skip(1)
									.findFirst())));
		
		for(Map.Entry<String,Optional<Employee>> entry:empList1.entrySet()) {
			System.out.println();
		}
		
		// Question - 9
		/*
		 * 🎯 Task : 
					Group words by their first character.
					But inside each group:
					Convert words to uppercase
					Sort them descending
					Collect into list : Map<Character, List<String>>
		 */
		List<String> wordsList = List.of(
			    "apple",
			    "banana",
			    "avocado",
			    "blueberry",
			    "apricot"
			);
		Map<Character,List<String>> wordList =
				wordsList.stream()
					.collect(Collectors.groupingBy(
							word -> word.charAt(0),
							Collectors.collectingAndThen(
									Collectors.toList(), // a-> [apple,avocado,apricot],b-[banana,blueberry]
									list -> list.stream()
										.map(word -> word.toUpperCase())
										.sorted(Comparator.reverseOrder())
										.collect(Collectors.toList()))));
		
		// Question - 10
		/*
		 * 🎯 Task : 
						Create a Map of word → length of word
						Return type: Map<String, Integer>
		 */
		List<String> words = List.of(
			    "java",
			    "stream",
			    "api",
			    "lambda"
			);
		Map<String,Integer> wordList1 =
				words.stream()
					.collect(Collectors.toMap(
							word -> word,
							String::length,
							(a,b) -> a));
		
		// Question - 11
		/*
		 * 🎯 Task :
					Create a Map where:
					key   = first letter
					value = number of words starting with that letter
					Return type: Map<Character, Long>
		 */
		List<String> wordsList1 = List.of(
			    "apple",
			    "banana",
			    "avocado",
			    "blueberry",
			    "apricot"
			);
		Map<Character,Long> wordList2 =
				wordsList1.stream()
					.collect(Collectors.groupingBy(
							word -> word.charAt(0),
							Collectors.counting()));
		
		// Question - 12
		/*
		 * 🎯 Task : 
					Create a Map:
					key   = first letter
					value = concatenation of words with comma
					Return type: Map<Character, String>
		 */
		Map<Character,String> wordList3 =
				words.stream()
					.collect(Collectors.groupingBy(
							word -> word.charAt(0),
							Collectors.joining(",","[","]"))); // joining(delimeter,prefix,suffix) , return type -> String
		
		// Question - 13
		/*
		 * 🎯 Task :
					Create a Map of:
					word → frequency
					Return type: Map<String, Long>
		 */
		String sentence = "java stream api stream java";
		
		Map<String,Long> freq = Arrays.stream(sentence.split(" "))
														.map(String::toLowerCase)
														.collect(Collectors.groupingBy(
																Function.identity(),
																Collectors.counting()));
			
		// Question - 14
		/*
		 * 🎯 Task :
					Create a Map:
					key   → first letter
					value → longest word in that group
					Return type :  Map<Character, Optional<String>>
		 */
		Map<Character,Optional<String>> longWordList =
				wordsList1.stream()
					.collect(Collectors.groupingBy(
							word->word.charAt(0),
							Collectors.maxBy(
									Comparator.comparing(String::length))));
		
		// Question - 15
		/*
		 * 🎯 Task :
					Create a Map where
					key   → word length
					value → list of words having that length
					Return type: Map<Integer, List<String>>
		 */
		Map<Integer,List<String>> lengthWordList =
				wordsList1.stream()
					.collect(Collectors.groupingBy(
							String::length,
							Collectors.toList()));
		
		// Question - 16
		/*
		 * 🎯 Task : 
					Create a Map where
					key   → word length
					value → number of words having that length
					Return type: Map<Integer, Long>
		 */
		Map<Integer,Long> sameLengthWordCount = 
				wordsList1.stream()
					.collect(Collectors.groupingBy(
							String::length,
							Collectors.counting()));
		
		// Question - 17
		/*
		 * 🎯 Task :
					Create a Map where
					key   → word length
					value → longest word in that length group
					Return type: Map<Integer, Optional<String>>
		 */
		Map<Integer,Optional<String>> longestWordList =
				wordsList1.stream()
			    .collect(Collectors.groupingBy(
			            String::length,
			            Collectors.maxBy(String::compareTo)
			    ));
		
		// Question - 18
		/*
		 * Create a Map:
						key   → first letter
						value → number of distinct word lengths in that group
						Return type: Map<Character, Long>
		 */
//		List<String> wordsList1 = List.of(
//			    "apple",
//			    "banana",
//			    "avocado",
//			    "blueberry",
//			    "apricot"
//			);
		Map<Character, Long> resultSet =
		        wordsList1.stream()
		                .collect(Collectors.groupingBy(
		                        word -> word.charAt(0),
		                        Collectors.collectingAndThen(
		                                Collectors.mapping(String::length, Collectors.toSet()),
		                                set -> (long) set.size()
		                        )
		                ));
		
		// Question - 19
		/*
		 * Create a Map:
							key   → first letter
							value → average length of words in that group
							Return type: Map<Character,Double>
		 */
		Map<Character,Double> AverageLengthWordList =
				wordsList1.stream()
					.collect(Collectors.groupingBy(
							word->word.charAt(0),
							Collectors.averagingInt(String::length)));
		
		// Question - 20
		/*
		 * Create a Map:
							key   → first letter
							value → total length of all words in that group
							Return type: Map<Character, Integer>
		 */
		Map<Character,Integer> totalLengthCount =
				wordsList1.stream()
					.collect(Collectors.groupingBy(
							word->word.charAt(0),
							Collectors.summingInt(String::length)));
		
		// Question - 21
		/*
		 * Create a Map:
						key   → first letter
						value → shortest word in that group
						return type: Map<Character, Optional<String>>
		 */
		Map<Character,Optional<String>> shortestWordGroup =
				wordsList1.stream()
					.collect(Collectors.groupingBy(
							word->word.charAt(0),
							Collectors.minBy(Comparator.comparing(String::length))));
		
		// Question - 22
		/*
		 * Create a Map:
						key   → first letter
						value → number of characters across all words in that group
						Return type:
						Map<Character, Integer>
		 */
		Map<Character,Integer> characterSum =
				wordsList1.stream()
					.collect(Collectors.groupingBy(
							word->word.charAt(0),
							Collectors.reducing(0,String::length, (a,b) -> a+b)));
		
		// Question - 23
		/*
		 * Create a Map:
						key   → first letter
						value → concatenation of the longest and shortest word in that group
						return type: 	Map<Character, String>
		 */
//		List<String> wordsList1 = List.of(
//	    "apple",
//	    "banana",
//	    "avocado",
//	    "blueberry",
//	    "apricot"
//	);
		// first way
//		Map<Character, String> concatShortAndLong =
//		        wordsList1.stream()
//		                .collect(Collectors.groupingBy(
//		                        word -> word.charAt(0),
//		                        Collectors.collectingAndThen(
//		                                Collectors.toList(),
//		                                (List<String> list) -> {
//		                                    String shortestWord = list.stream()
//		                                            .min(Comparator.comparing(String::length))
//		                                            .orElse("");
//
//		                                    String longestWord = list.stream()
//		                                            .max(Comparator.comparing(String::length))
//		                                            .orElse("");
//
//		                                    return shortestWord + longestWord;
//		                                }
//		                        )
//		                ));
		Map<Character, String> resultSet1 =
		        wordsList1.stream()
		                .collect(Collectors.groupingBy(
		                        word -> word.charAt(0),
		                        Collectors.collectingAndThen(
		                                Collectors.toList(),
		                                list -> list.stream().collect(
		                                        Collectors.teeing(
		                                                Collectors.minBy(Comparator.comparing(String::length)),
		                                                Collectors.maxBy(Comparator.comparing(String::length)),
		                                                (min, max) -> min.orElse("") + "-" + max.orElse("")
		                                        )
		                                )
		                        )
		                ));
		
		// Question - 24
		/*
		 * Create a Map:
						key   → first letter
						value → set of distinct word lengths in that group
						Return type: Map<Character, Set<Integer>>
		 */
		Map<Character, Set<Integer>> resultSet3 =
		        wordsList1.stream()
		                  .collect(Collectors.groupingBy(
		                          word -> word.charAt(0),
		                          Collectors.mapping(
		                                  String::length,
		                                  Collectors.toSet()
		                          )));

		// Question - 25
		// count frequency of word 
		String[] str = {"van","van","van","man","ann","ann","man","can"};
		// output -> Map<String,Integer> -> {can=1,ann=2,man=3,van=3}
		Arrays.stream(str)
			.collect(Collectors.groupingBy(
					Function.identity(),
					Collectors.counting()));
					
		// Question - 26
		/*
		 * List<String> words = List.of(
				    "apple",
				    "banana",
				    "apricot",
				    "blueberry"
				);
			Create a Map:
						key   → first letter
						value → number of vowels across all words in that group
						Return type: Map<Character, Integer>
		 */
		Map<Character,Integer> resultSet4 = 	
				wordsList1.stream()
							.collect(Collectors.groupingBy(
									word->word.charAt(0),
									Collectors.summingInt(
											word ->  (int) word.chars()
															.mapToObj(c -> (char) c)
															.filter(c -> "aeiou".indexOf(c) >= 0)
															.count())
									)
							);
//		for(Map.Entry<Character,Integer> entry : resultSet4.entrySet()) {
//			System.out.println(entry.getKey() + " " + entry.getValue());
//		}
		
		// Question - 27
		/*
		 * Create a Map:
				key   → first letter
				value → word with maximum number of vowels
				Return type: Map<Character, Optional<String>>
		 */
		List<String> wordsList2 = List.of(
			    "apple",
			    "banana",
			    "apricot",
			    "bluebeerry"
			);
		
		Map<Character, Optional<String>> resultSet5 =
				wordsList2.stream()
					.collect(Collectors.groupingBy(
							word->word.charAt(0),
							Collectors.maxBy(
									Comparator.comparing(
											word -> word.chars()
															.mapToObj(c -> (char) c)
															.filter(c -> "aeiou".indexOf(c) >= 0)
															.count()))));
		
//		for(Map.Entry<Character, Optional<String>> entry: resultSet5.entrySet()) {
//			System.out.println(entry.getKey() +  " " + entry.getValue().get());
//		}
		
		// Question - 28
		/*
		 * Create a Map:
						key   → first letter
						value → list of words sorted by vowel count descending
						Return type: Map<Character, List<String>>
		 */
		Map<Character, List<String>> resultSet6 =
				wordsList2.stream()
					.collect(Collectors.groupingBy(
							word->word.charAt(0),
							Collectors.collectingAndThen(
									Collectors.toList(), 
									list -> list.stream()
												.sorted(
														Comparator.comparingLong(
																word -> word.chars()
																				.filter(
																						c -> "aeiou".indexOf(c) >=0 )
																				.count()
																)).toList())));
//		for(Map.Entry<Character, List<String>> entry:resultSet6.entrySet()) {
//			System.out.println(entry.getKey() + " :");
//			for(String word:entry.getValue()) {
//				System.out.println(word);
//			}
//		}
		
		// Question - 29
		/*
		 * Create a Map:
					key   → first letter
					value → concatenation of words sorted by length ascending
					Return type: Map<Character, String>
		 */
		Map<Character, String> resultSet7 =
				wordsList2.stream()
					.collect(Collectors.groupingBy(
							word->word.charAt(0),
							Collectors.collectingAndThen(
									Collectors.toList()	, 
									list -> list.stream()
												  .sorted(Comparator.comparing(String::length))
												  .collect(Collectors.joining(","))
							)
						));
		
		// Question - 30
		/*
		 * Create a Map:
						key   → first letter
						value → list of words with duplicates removed and sorted alphabetically
						Return type: Map<Character,List<String>>
		 */
		Map<Character,List<String>> resultSet8 =
				wordsList2.stream()
								 .collect(Collectors.groupingBy(
										 	 word ->word.charAt(0),
										 	 Collectors.collectingAndThen(
										 			 	Collectors.toList(),
										 			 	list -> list.stream()
										 			 				  .distinct()
										 			 				  .sorted().toList()
										 			 )
										 	)
								);
		
		// Question - 31
		/*
		 * Create a Map:
				key   → first letter
				value → number of distinct vowels appearing in that group
				Return type: Map<Character,Integer>
				⚠ Requirements
							groupingBy
							mapping
							flatMap
							toSet
		 */
		List<String> wordsList3 = List.of(
			    "apple",
			    "banana",
			    "apricot",
			    "blueberry"
			);
		Map<Character,Integer> resultSet9=
				wordsList3.stream()
								 .collect(Collectors.groupingBy(
										 			word->word.charAt(0),
										 			))
	}
}


















