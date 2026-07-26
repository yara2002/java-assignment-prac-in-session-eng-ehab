package yaraTwo;

import java.util.Scanner;

public class ConditionalStatement {
    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        System.out.println("Enter a number to decide even or odd");
        int number = sc.nextInt();

        if(number >= 0){
           if(number == 0){
               System.out.println("The number is zero");
           } else if (number % 2 == 0) {
               System.out.println("The number " + number + " is even");
           } else {
               System.out.println("The number " + number + " is odd");
           }
       }else {
            System.out.println("Negative numbers are not allowed");
        }
    }
}
