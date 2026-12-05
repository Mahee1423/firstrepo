package gutPractice;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class Stream22 {

	public static void main(String[] args) {
		
		
		
		List<Employee> employees = Arrays.asList(
				new Employee(101, "Amit", 40000, 1, 25),
				new Employee(102, "Raj", 60000, 2, 30),
				new Employee(103, "Sai", 50000, 1, 28),
				new Employee(104, "Anil", 70000, 2, 32),
				new Employee(105, "Priya", 60000, 1, 27),
				new Employee(106, "Ravi", 35000, 3, 24),
				new Employee(107, "Amit", 45000, 2, 26),
				new Employee(108, "Neha", 80000, 3, 35)
			);

			List<Department> departments = Arrays.asList(
			    new Department(1, "IT"),
			    new Department(2, "HR"),
			    new Department(3, "Finance")
			);
			// hihhest salary
//			Employee highest=employees.stream()
//					        .max(Comparator.comparingDouble(d->d.getSalary()))
//					        .orElse(null);
//			
//			System.out.println(highest);
			
			
			
			//sec highest distinct salary
//			
//			double sechighest=employees.stream()
//					          .map(e->e.getSalary())
//					          .sorted(Comparator.reverseOrder())
//					          .distinct()
//					          .skip(1)
//					          .findFirst()
//					          .orElse(0.0);
//			
//			System.out.println(sechighest);
//			
			// top 3 highest paid
			
			List <Double> topthree=employees.stream()
					        .map(e->e.getSalary())
					        .sorted(Comparator.reverseOrder())
					        .distinct()
					        .limit(3)
					        .collect(Collectors.toList());
			
			System.out.println(topthree);
			
			
			//sort employee by salary in desc
			
			List<Double> sort=employees.stream()
					          .map(e->e.getSalary())
					          .sorted(Comparator.reverseOrder())
					          .collect(Collectors.toList());
			
			System.out.println(sort);
					        
					//whose sal is >500000
			
			List<Double> greater=employees.stream()
					             .map(e->e.getSalary())
					             .filter(e->e>50000)
					             .collect(Collectors.toList());
			
			System.out.println(greater);
			
			
			//duplicate names
			
			List<String> names=employees.stream()
					           .map(e->e.getEmpName())
					           .filter(name->employees.stream()
					                  .filter(e->e.getEmpName().equals(name))
					           .count()>1)
					           .distinct()
					           .collect(Collectors.toList());
			
			System.out.println("duplicate names" + names );
			
			//frequency of names
			
			Map<String,Long> freq=employees.stream()
					                  .collect(Collectors.groupingBy(e->e.getEmpName(),Collectors.counting()));
			
			System.out.println("freq names" +freq);
			
			//avg salary
			
			double avg=employees.stream()
					   .mapToDouble(e->e.getSalary())
					   .average()
					   .orElse(0.0);
			
			System.out.println("avg sal" + avg);
			
			
			//deptarment
			//group employee by id
			
			Map<Integer, List<Employee>> result=employees.stream()
					                             .collect(Collectors.groupingBy(e->e.getDeptId()));
			
			System.out.println("group byid" +result);
			
			
			//count employees in each dept
			Map<Integer, Long> countemp=employees.stream()
                                                .collect(Collectors.groupingBy(e->e.getDeptId(),Collectors.counting()));
			
			System.out.println(" count emp" + countemp);
			
			
			//avg sal of each dept
			Map<Integer, Double> depavgsal=employees.stream()
                    .collect(Collectors.groupingBy(e->e.getDeptId(),Collectors.averagingDouble(e->e.getSalary())));
			
			System.out.println("dept avg sal"+ depavgsal);
			
                   //highest paid emp in each dept
			Map<Integer, Optional<Employee>> highdep=employees.stream()
                    .collect(Collectors.groupingBy(e->e.getDeptId(),Collectors.maxBy(Comparator.comparing(e->e.getSalary()))));
			
			System.out.println("highest sal from each dept" + highdep);
                    
			
			//total sal paid in each dept
			
			Map<Integer,Double> totalsal=employees.stream()
					                     .collect(Collectors.groupingBy(e->e.getDeptId(),Collectors.summingDouble(e->e.getSalary())));

			
			System.out.println("total sal paid in each dept" + totalsal);
			
			
			


			
			
			
			
			
	}

}
