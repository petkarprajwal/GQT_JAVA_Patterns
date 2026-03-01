import java.util.Scanner;

public class Program13{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
	    System.out.println("Enter the number of lines: ");
	    int n=sc.nextInt();

	    for(int i=0;i<n;i++) {
	    	for(int j=0;j<=n-1-i;j++) {
                    System.out.print("*"+ " ");
	    			
	    		
	    	}
            System.out.println();
	    }
	    sc.close();
	}

}

/*
Enter the number of lines: 
5
* * * * * 
* * * *
* * *
* *
*
*/



