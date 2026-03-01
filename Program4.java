import java.util.Scanner;

class Program4
{
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the size of square/matrix:");
		int n=sc.nextInt();
		int a[][]=new int[n][n];

		for(int i=0;i<n;i++){
			for(int j=0;j<n;j++){
				a[i][j]=i+1;
			}
		}
		
		//display
		for(int i=0;i<n;i++){
			for(int j=0;j<n;j++){
				System.out.print(a[i][j]+" ");
			}
			System.out.println();
			
		}
	}
}

//output 
//enter the size of the sqaure/matrix: 5
//1 1 1 1 1 
//2 2 2 2 2 
//3 3 3 3 3 
//4 4 4 4 4 
//5 5 5 5 5 

		