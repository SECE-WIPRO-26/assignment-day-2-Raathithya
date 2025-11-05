package day2;

import java.util.Scanner;

public class qes4 {
    public static int secondLastDigit(int number) {
        number = Math.abs(number);
        if (number < 10) {
            return -1; 
        }
        int digit = (number / 10) % 10; 
        return digit;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int result = secondLastDigit(num);
        if (result == -1)
            System.out.println("The number " + num + " has no second last digit. Returned: -1");
        else
            System.out.println("The second last digit of " + num + " is: " + result);
        sc.close();
    }
}