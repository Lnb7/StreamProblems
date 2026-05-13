package completableFuture_problems;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class EmployeeTrainingProcessor {
    public static void main(String[] args) throws ExecutionException, InterruptedException {

        List<Employee> employeeList = Arrays.asList(
                new Employee(101,
                        "Loki",
                        "loki@company.com",
                        true,
                        false),
                new Employee(
                        102,
                        "Rahul",
                        "rahul@company.com",
                        false,
                        true
                ),
                new Employee(
                        103,
                        "Ankit",
                        "ankit@company.com",
                        false,
                        false
                ),
                new Employee(
                        104,
                        "Priya",
                        "priya@company.com",
                       true,
                        true
                ), new Employee(
                        105,
                        "Sneha",
                        "sneha@company.com",
                        true,
                        false
                )
        );


        CompletableFuture<List<Employee>> future = CompletableFuture.supplyAsync(() -> employeeList);
                //.thenApplyAsync((employee) ->  employee.stream().filter("true".equalsIgnoreCase(employee.getN)) );
        System.out.println(future.get());
    }
}
