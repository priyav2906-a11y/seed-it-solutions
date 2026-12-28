/**
 * Problem: Q0.278 - Reverse Odd Length Words in Sentence
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-28
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      String s=sc.nextLine();
      int len=s.length();
      int start=0;
      for(int i=0;i<=len;i++){
        if(i==len||s.charAt(i)==' '){
          int wlen=i-start;
          if(wlen%2!=0){
            for(int j=i-1;j>=start;j--)
              {
                System.out.print(s.charAt(j));
              }
          }
          else{
            for(int j=start;j<i;j++)
              {
                System.out.print(s.charAt(j));
          }
          
        }
          if(i<len)
          {
            System.out.print(" ");
          }
        start=i+1;
      }
    }
    }
}
