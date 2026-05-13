package Problems.recordClass;

public class MainDemo {
    public static void main(String[] args) {
        EmployeeRecord employeeRecord = new EmployeeRecord(1,"Aman","Rai");
        EmployeeRecord.empToken = 10;
        employeeRecord.getFullName();
        int token = EmployeeRecord.getToken();
        System.out.println("Token is : " + token);
    }
}
