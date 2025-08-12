/**
 * @author xanny(arjun)
 */

import java.util.Scanner;

public class comparison {
    public static void main(String[] args) {
        int a, b ,c,d;
        Scanner input = new Scanner(System.in);
        System.out.println("Enter first number: ");
        a = input.nextInt();
        System.out.println("Enter second number: ");
        b = input.nextInt();
        System.out.println("Enter third number: ");
        c = input.nextInt();
        if (a>b){
            d =a;
        } else {
            d = b;
        }
        if (c>d){
            d = c;
        }
        System.out.println("The largest number is: " + d);
    }
}
