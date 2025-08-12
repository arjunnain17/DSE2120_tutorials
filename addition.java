/**
 * @author xanny(arjun)
 */

import java.util.Scanner;

public class addition {
    public static void main(String[] args) {
        int a , b;
        Scanner input = new Scanner(System.in);
        System.out.println("Enter first number: ");
        a = input.nextInt();
        System.out.println("Enter second number: ");
        b = input.nextInt();
        System.out.println("The sum of "+ a + " and " + b + " is: " + (a + b));    
    }
}
