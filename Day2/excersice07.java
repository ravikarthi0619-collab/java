//Check whether a number is even or odd
package Day2;

import java.util.Scanner;

public class excersice07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number here: ");
        int num = sc.nextInt();

        if (num % 2 == 0) {
            System.out.println("The Number entered is an Even Number");
        } else {
            System.out.println("The entered number is a Odd Number");
        }
    }
}