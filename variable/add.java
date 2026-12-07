// class add {
//     public static void main(String[] args){
//         int a = 14;
//         int b = 16;
//         int sum = a + b;
//         System.out.println("the sum of a and b is;" +sum);
//         int mul = a * b;
//         System.out.println(mul);

//     }
    
// }

import java.util.Scanner;

public class add {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first number:");
        int a = sc.nextInt();

        System.out.println("Enter second number:");
        int b = sc.nextInt();

        int sum = a + b;

        System.out.println("The sum of a and b is: " + sum);

        sc.close();
    }
}