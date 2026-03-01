import java.util.Scanner;

public class Program24{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the square dimension :");
		int n=sc.nextInt();
		int low=0;
		int high=n-1;
		int mid=(low+high)/2;
		char a[][]= new char[n][n];
		
		
		for(int i=low;i<=high;i++) {
			for(int j=low;j<=high;j++) {
				if(i==mid && j==mid) {
					a[i][j]=' ';
				}
				else {
					a[i][j]='@';
				}
			}
		}
		
		for(int i=low;i<=high;i++) {
			for(int j=low;j<=high;j++) {
				System.out.print(a[i][j]+" ");
			}
			System.out.println();
		}
		
		sc.close();

	}

}

/*
Enter the square dimension :
7
@ @ @ @ @ @ @ 
@ @ @ @ @ @ @ 
@ @ @ @ @ @ @ 
@ @ @   @ @ @ 
@ @ @ @ @ @ @ 
@ @ @ @ @ @ @ 
@ @ @ @ @ @ @ 

*/
