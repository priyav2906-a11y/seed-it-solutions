/**
 * Problem: Q0.269 - Most Frequent Character in String
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-31
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      String s=sc.nextLine();
      int []f=new int[300];
      char max=' ';
      int m=0;
      for(int i=0;i<s.length();i++){
        char ch=s.charAt(i);
        if(ch!=' '){
          f[ch]++;
        }
      }
      for(int i=0;i<s.length();i++){
        char ch=s.charAt(i);
          if(ch!=' '&&f[ch]>m){
            m=f[ch];
            max=ch;
            
          }
        }
      System.out.println(max+":"+m);
      
    }
}
