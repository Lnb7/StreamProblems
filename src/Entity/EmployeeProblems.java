package Entity;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class EmployeeProblems {
    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
                new Employee(1,  "Alice",   "Engineering", "Senior Dev",    95000, 30, "New York",    7),
                new Employee(2,  "Bob",     "Engineering", "Junior Dev",    55000, 24, "Austin",      2),
                new Employee(3,  "Charlie", "Engineering", "Tech Lead",    120000, 35, "New York",   10),
                new Employee(4,  "Diana",   "HR",          "HR Manager",    70000, 40, "Chicago",    12),
                new Employee(5,  "Eve",     "HR",          "HR Executive",  45000, 27, "Chicago",     3),
                new Employee(6,  "Frank",   "Finance",     "Analyst",       60000, 29, "Austin",      5),
                new Employee(7,  "Grace",   "Finance",     "Sr. Analyst",   80000, 33, "New York",    8),
                new Employee(8,  "Hank",    "Engineering", "Senior Dev",    95000, 31, "Seattle",     7),
                new Employee(9,  "Ivy",     "Marketing",   "Manager",       75000, 36, "Chicago",     9),
                new Employee(10, "Jack",    "Marketing",   "Executive",     48000, 25, "Austin",      2),
                new Employee(11, "Karen",   "Finance",     "Manager",       90000, 38, "Seattle",    11),
                new Employee(12, "Leo",     "Engineering", "Junior Dev",    52000, 23, "Austin",      1),
                new Employee(13, "Mona",    "HR",          "HR Executive",  46000, 26, "Seattle",     3),
                new Employee(14, "Ned",     "Marketing",   "Sr. Executive", 62000, 30, "New York",    6),
                new Employee(15, "olivia",  "Engineering", "Tech Lead",    115000, 34, "Chicago",     9)
        );

        // 1. Get the list of all employee names in uppercase
        List<String> nameUpperCase = employees.stream().map(e -> e.getName().toUpperCase()).collect(Collectors.toList());
        System.out.println("Employee name in upper case : " + nameUpperCase);

        // 2.Find all employees from the "Engineering" department.
        List<Employee> engineerEmployees = employees.stream().filter(e -> e.getDepartment()
                .equalsIgnoreCase("Engineering")).collect(Collectors.toList());


        // 3.Get all employees whose salary > 70,000, sorted by salary descending.
        List<Employee> salary = employees.stream().filter(e -> e.getSalary() > 70000)
                .sorted(Comparator.comparingDouble(Employee::getSalary)).collect(Collectors.toList());
        System.out.println("employees whose salary > 70,000, sorted by salary descending : " + salary);

        // 4.Find the total salary of all employees.
        double sumSalary = employees.stream().mapToDouble(Employee::getSalary).sum();

        // 5.Count the number of employees in each department.
        Map<String, Long> departmentWishEmployeeCount = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));
        System.out.println("number of employees in each department :" + departmentWishEmployeeCount);

        // 6.Find the highest-paid employee in each department
        Map<String, Optional<Employee>> maxSalaryByDepartment = employees.stream().collect(Collectors.groupingBy(Employee::getDepartment,
                Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary))));
        System.out.println("highest-paid employee in each department : " + maxSalaryByDepartment);

        // 7.Find the average salary per department
        Map<String, Double> avgSalaryByDepartment = employees.stream().collect(Collectors
                .groupingBy(Employee::getDepartment, Collectors.averagingDouble(Employee::getSalary)));
        System.out.println("average salary per department : " + avgSalaryByDepartment);

        // 8.Group employees by city and list their names
        Map<String, List<String>> cityWishEmployee = employees.stream().collect(Collectors
                .groupingBy(Employee::getCity, Collectors.mapping(Employee::getName, Collectors.toList())));
        System.out.println("employees by city and list their names :" + cityWishEmployee);


        // 9.Find departments where average salary > 70,000
        List<String> avgSalaryDeptWish = employees.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.averagingDouble(Employee::getSalary)))
                .entrySet().stream().filter(e -> e.getValue() > 70000).map(Map.Entry::getKey).collect(Collectors.toList());
        System.out.println("departments where average salary > 70,000 : " + avgSalaryDeptWish);

        // 10. Get the 2nd highest salary across all employees
        Double ndHighestSal = employees.stream().map(e -> e.getSalary()).sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
        System.out.println("2nd highest salary across all employees :" + ndHighestSal);

        // 11. Group employees by department, then by designation
        Map<String, Map<String, List<String>>> deptDesignationWishEmp = employees.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.groupingBy(
                Employee::getDesignation,
                Collectors.mapping(Employee::getName, Collectors.toList())
        )));
        System.out.println("employees by department, then by designation :" + deptDesignationWishEmp);

        // 12.Find employees who have the same salary (duplicate salaries)
        List<Map.Entry<Double, List<String>>> duplicateSalary = employees.stream().collect(Collectors.groupingBy(Employee::getSalary, Collectors.mapping(Employee::getName, Collectors.toList())))
                .entrySet().stream().filter(e -> e.getValue().size() > 1).collect(Collectors.toList());
        System.out.println("duplicate salaries :" + duplicateSalary);

        // 13.Find the department with the highest total salary budget
        Map.Entry<String, Double> highestSalDept = employees.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.summingDouble(Employee::getSalary)))
                .entrySet().stream().max(Map.Entry.comparingByValue()).orElse(null);
        System.out.println("department with the highest total salary budget : " + highestSalDept);

        // 14. Get the top 2 earners from each department
        Map<String, List<Employee>> top2EarnerByDept = employees.stream().collect(Collectors.groupingBy(Employee::getDepartment,
                Collectors.collectingAndThen(
                        Collectors.toList(),
                        list -> list.stream().sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                                .limit(2).collect(Collectors.toList())
                )));
        System.out.println(" top 2 earner each deprtment :" + top2EarnerByDept);

        // 15.Partition employees into experienced (≥ 7 yrs) and freshers (< 7 yrs)
        Map<Boolean, List<Employee>> partitionedBy = employees.stream().collect(Collectors.partitioningBy(e -> e.getYearsOfExperience() >= 7));
        System.out.println("Experienced: " + partitionedBy.get(true));
        System.out.println("Freshers: "    + partitionedBy.get(false));

        // 16.Find the department with the maximum number of employees
        Map.Entry<String, Long> maxEmployeDeptWish = employees.stream().collect(Collectors.groupingBy(Employee::getDepartment,
                Collectors.counting())).entrySet().stream().max(Map.Entry.comparingByValue()).get();
        System.out.println("department with the maximum number of employees : " + maxEmployeDeptWish);



    }
}
