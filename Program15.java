import java.util.Scanner;

public class Program15 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
	    System.out.println("Enter the number of rows: ");
	    int m=sc.nextInt();
        System.out.println("Enter the number of columns: ");
	    int n=sc.nextInt();
	    char a[][]=new char[m][n];
	    
	    for(int i=0;i<m;i++) {
	    	for(int j=0;j<n;j++) {
	    		if(j<=i) {
	    			a[i][j]='#';
	    			
	    			
	    		}
	    		else {
	    			a[i][j]='*';
	    		}
	    	}
	    }
	    
	    for(int i=0;i<m;i++) {
	    	for(int j=0;j<n;j++) {
	    		System.out.print(a[i][j]+" ");
	    		
	    	}
	    	System.out.println();
	    }
	    sc.close();
	}

}

/*
Enter the number of rows: 
5
Enter the number of columns: 
6
# * * * * * 
# # * * * *
# # # * * *
# # # # * * 
# # # # # *

*/