package day4;

import java.util.Scanner;
   
public class Main {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the amount");
		int a=sc.nextInt();
		System.out.println("500 notes--->"+a/500);
		a=a%500;
		System.out.println("200 notes--->"+a/200);
		a=a%200;
		System.out.println("100 notes--->"+a/100);
		a=a%100;
		System.out.println("50 notes--->"+a/50);
		a=a%50;
		System.out.println("10 notes--->"+a/10);
		a=a%10;
		System.out.println("5 coins--->"+a/5);
		a=a%5;
		System.out.println("2 coins--->"+a/2);
		a=a%2;
		System.out.println("1 coins--->"+a/1);
		a=a%1;
		
		
		
		        // printing a-z
		
				for(int i=0;i<26;i++) {
					System.out.println((char)(i+97));
				}
				// another method
				
				for(char ch='A';ch<='Z';ch++) {
					System.out.println(ch+" ");
				}
				
				// all 3 digits palindrome numbers
				
				for(int i=1;i<=9;i++) {
					for(int j=0;i<=9;i++) {
						System.out.println(i+""+j+""+i);
					}
				}
				
	}
}
