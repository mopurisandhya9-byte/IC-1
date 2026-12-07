import java.util.Scanner;

public class EmployeeAttendanceSalary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter monthly salary:");
        double salary = sc.nextDouble();

        System.out.println("enter working days");
        int totalworkingdays = sc.nextInt();

        System.out.println("enter actual Working days:");
        int actualworkingdays = sc.nextInt();

        double DailySalary = salary / totalworkingdays;

        double PayableSalary = DailySalary * actualworkingdays;

        System.out.println("Payable salary:" + PayableSalary);

    }
}
