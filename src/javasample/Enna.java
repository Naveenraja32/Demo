package javasample;

import java.util.*;
public class Enna{
  public static void main(String args[]){
    Scanner sa = new Scanner(System.in);
    int n, rem = 0, rev = 0;
    System.out.println("Enter a no:");
    n=sa.nextInt();
    int t=n;
    while(n!=0){
      rem=n%10;
      rev=rev*10+rem;
      n/=10;
    }
    if (rev==t) {
      System.out.println("Number "+t+" is palindrome");
      
    }
    else{
      System.out.println("Number "+t+" isn't palindrome");
    }
    
    sa.close();
  }
} 
