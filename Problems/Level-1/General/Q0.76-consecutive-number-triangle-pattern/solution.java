/**
 * Problem: Q0.76 - Consecutive Number Triangle Pattern
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-22
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      int n=sc.nextInt();
      for(int i=0;i<n;i++)
        {
        for(int j=0;j<=i;j++)
          {
          System.out.print(j+1);
          }
        System.out.print("\n");
        }
    }
}
