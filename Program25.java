import java.util.Scanner;

public class Program25 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the value of n");
		int n=sc.nextInt();
		
		char a[][]=new char[n][n];
		
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				if(i==j){
					System.out.print("@ ");
				}
				else {
					System.out.print(". ");
				}
			}
			System.out.println();
		}
		
	}

}

/*
Enter the value of n
7
@ . . . . . . 
. @ . . . . . 
. . @ . . . . 
. . . @ . . . 
. . . . @ . . 
. . . . . @ . 
. . . . . . @ 

*/