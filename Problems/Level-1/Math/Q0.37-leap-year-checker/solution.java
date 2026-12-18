/**
 * Problem: Q0.37 - Leap Year Checker
 * Category: Math
 * Difficulty: Beginner
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-18
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      int year=sc.nextInt();
      if((year%400==0)||((year%4==0)&&(year%100!=0)))
         {
        System.out.println("Leap Year");
         }
      else
      {
        System.out.println("Not a Leap Year");
      }
    }
}
