package day2;

import java.util.Scanner;
public class qes1 {
    public static int isEven(int number) {
        if (number % 2 == 0)
            return 2; 
        else
            return 1; 
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int result = isEven(num);
        if(result==2)
            System.out.println("The number is EVEN. Function returned: " + result);
        else
            System.out.println("The number is ODD. Function returned: " + result);
        sc.close();
    }
}
