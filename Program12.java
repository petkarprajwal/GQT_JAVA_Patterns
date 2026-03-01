import java.util.Scanner;

public class Program12{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
	    System.out.println("Enter the number of lines: ");
	    int n=sc.nextInt();
	    
	    
	    for(int i=0;i<n;i++) {
            int count=1;
	    	for(int j=0;j<=i;j++) {
                    System.out.print(count+ " ");
                    count++;	
	    	}
            System.out.println();
	    }
	    

	    sc.close();
	}

}

/*
Enter the number of lines: 
5
1 
1 2 
1 2 3 
1 2 3 4 
1 2 3 4 5 
*/



