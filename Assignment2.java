package Lec3;
import java.util.Scanner;
import java.time.LocalDate;
public class Assignment2 {
    public static void main(String[] args){
        Scanner scanner = new Scanner (System.in);
        System.out.print ("Enter fullname: ");
        String fullname = scanner.nextLine();
        System.out.print ("Enter student ID: ");
        int studentId = scanner.nextInt();
        scanner.nextLine();
        System.out.print ("Enter hometown: ");
        String hometown = scanner.nextLine();
        System.out.print ("Enter gpa: ");
        float gpa = Float.parseFloat(scanner.nextLine());
        System.out.print ("Enter mayjor: ");
        String mayjor = scanner.nextLine();
        System.out.print ("Enter Scholarship: ");
        boolean scholarship = scanner.nextBoolean();
        scanner.nextLine();
        System.out.print ("Enter Day of birth: ");
        LocalDate dob = LocalDate.parse (scanner.nextLine());
        System.out.print ("Full name: " + fullname
                + "\nStudent ID: " + studentId
                + "\nHometown: " + hometown
                + "\nGPA: " + gpa
                + "\nMayjor: " + mayjor
                + "\nScholarship: " + scholarship
                + "\nDay of birth: " + dob);
    }
}
