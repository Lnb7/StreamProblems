package Problems.recordClass;

public record EmployeeRecord(int id,String firstName, String lastName) {
    static int empToken;
    public EmployeeRecord{
        if (id > 100)
            new RuntimeException("Id can not more than 100");
    }
    public void getFullName(){
        System.out.println(firstName + lastName);
    }

    public static int getToken(){
        return empToken;
    }
}

