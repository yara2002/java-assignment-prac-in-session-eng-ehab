package yaraOne;
import java.util.Locale;
public class FirstJavaProgram {
    public static void main(String[] args){
        System.out.println("Hello Big Boy!");

        String firstName = "Yara";
        String lastName = "Mostafa mohamed";
        String fullName = firstName + " " + lastName; //concatenation -> combining two strings together
        int age = 19;
        String dateOfBirth = "20/05/2002";
        String job = "Testing engineer";
        double income = 10.5;
        double tax = income * 0.15; //15% tax
        double netSalary= income - tax;

        // print
        System.out.println(
             "Hello my name is: " + fullName
            + "\nMy age is: " + age
            + "\nMy Date of birth is: " + dateOfBirth
            + "\nMy job is: " + job
            + "\nMy income is: " + netSalary);

        System.out.println("----------------------------------------------------");

        System.out.printf(Locale.US,"Hello my name is: %s%n"
                + "My age is: %d%n"
                + "My Data of birth is: %s%n"
                + "My job is: %s%n"
                + "My income is: %f%n" , fullName , age , dateOfBirth , job , netSalary);
    }
}























