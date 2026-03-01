package org.gqt.src.simplepatterns;

import java.util.Scanner;

public class Program28 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the square range:");
		int n=sc.nextInt();
		
		char a[][]=new char[n][n];
		
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				if(i==(0+n)/2) {
					a[i][j]='@';
					
				}
				else {
					a[i][j]='.';
				}
				
			}
		}
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				System.out.print(a[i][j]+" ");
			}
			System.out.println();
		}
		sc.close();

	}

}

/*
Enter the square range:
7
. . . . . . . 
. . . . . . . 
. . . . . . . 
@ @ @ @ @ @ @ 
. . . . . . . 
. . . . . . . 
. . . . . . . 

*/
