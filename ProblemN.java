package Sheet1;

import java.util.Scanner;

public class ProblemN {
     public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
 
        char x = sc.next().charAt(0);
 
        if (Character.isUpperCase(x))
        {
            System.out.println(Character.toLowerCase(x));
        }
        else
        {
            System.out.println(Character.toUpperCase(x));
        }
    }
}
