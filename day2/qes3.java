package day2;
import java.util.Scanner;
public class qes3 {
     public static int lastDigit(int number) {
        int digit = Math.abs(number % 10); 
        return digit;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int result = lastDigit(num);
        System.out.println("The last digit of " + num + " is: " + result);
        sc.close();
    }
}
