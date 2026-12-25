/**
 * Problem: Q0.181 - Check Palindrome Number
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-25
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      int n=sc.nextInt();
      int temp=0,ans=0,m=n;
      while(m!=0)
        {
          temp=m%10;
          ans=ans*10+temp;
          m=m/10;
        }
      if(ans==n)
        System.out.print("Yes");
      else
        System.out.println("No");
    }
}
