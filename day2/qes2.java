package day2;
import java.util.Scanner;
public class qes2 {
     public static int isOdd(int number) {
        if (number % 2 != 0)  
            return 2;          
        else
            return 1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int result =isOdd(num);
        if (result == 2)
            System.out.println("The number is ODD. Function returned: " + result);
        else
            System.out.println("The number is NOT ODD. Function returned: " + result);
        sc.close();
    }
}
