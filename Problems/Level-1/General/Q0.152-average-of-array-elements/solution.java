/**
 * Problem: Q0.152 - Average of Array Elements
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-23
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution her
      int n=sc.nextInt();
      int a[]=new int[n];
      int sum=0;
      int avg=0;
      for(int j=0;j<n;j++)
        {
          a[j]=sc.nextInt();
        }
      for(int i=0;i<n;i++)
        {
          sum=sum+a[i];
        }
      avg=sum/n;
      System.out.println(avg);
    }
}
