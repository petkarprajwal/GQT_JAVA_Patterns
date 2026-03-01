import java.util.Scanner;

public class Program10{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
	    System.out.println("Enter the number of lines: ");
	    int n=sc.nextInt();
	    
	    int count=1;
	    for(int i=0;i<n;i++) {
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
2 3
4 5 6
7 8 9 10
11 12 13 14 15 
*/


