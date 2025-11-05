package day2;

import java.util.Scanner;

public class qes5 {
    public static int sumOfLastDigits(int num1, int num2) {
        int lastDigit1 = Math.abs(num1 % 10); 
        int lastDigit2 = Math.abs(num2 % 10); 
        return lastDigit1 + lastDigit2; 
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int n1 = sc.nextInt();
        System.out.print("Enter second number: ");
        int n2 = sc.nextInt();
        int result = sumOfLastDigits(n1, n2);
        System.out.println("The sum of the last digits of " + n1 + " and " + n2 + " is: " + result);
        sc.close();
    }
}
