package Lessons.IfElse;

import java.util.*;

public class IfElse6 {
    public static void main(String[] args) {
        Scanner input1 = new Scanner(System.in);
        System.out.println("enter a score value");
        double score = input1.nextInt();

        if (score >= 60.0)
            System.out.println("D");
        else if (score >= 70.0)
            System.out.println("C");
        else if (score >= 80.0)
            System.out.println("B");
        else if (score >= 90.0)
            System.out.println("A");
        else
            System.out.println("F");
    }
}
