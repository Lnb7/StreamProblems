package stream.stream_employee;

public class Employee {
    private int id;
    private String name;
    private String department;
    private String designation;
    private double salary;
    private int age;
    private String city;
    private int yearsOfExperience;

    // Constructor
    public Employee(int id, String name, String department, String designation,
                    double salary, int age, String city, int yearsOfExperience) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.designation = designation;
        this.salary = salary;
        this.age = age;
        this.city = city;
        this.yearsOfExperience = yearsOfExperience;
    }

    // Getters
    public int getId()                  { return id; }
    public String getName()             { return name; }
    public String getDepartment()       { return department; }
    public String getDesignation()      { return designation; }
    public double getSalary()           { return salary; }
    public int getAge()                 { return age; }
    public String getCity()             { return city; }
    public int getYearsOfExperience()   { return yearsOfExperience; }

    @Override
    public String toString() {
        return name + " [" + department + " | " + designation + " | $" + salary + "]";
    }
}