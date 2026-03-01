import java.util.Scanner;

class Program16 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
	    System.out.println("Enter the number of rows: ");
	    int m=sc.nextInt();
        System.out.println("Enter the number of columns: ");
	    int n=sc.nextInt();
	    char a[][]=new char[m][n];

        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {

                if(j >= n - 1 - i) { //Condition to print from the last 
                    a[i][j] = '*';
                } else {
                    a[i][j] = '-';
                }
            }
        }

        // Printing pattern
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                System.out.print(a[i][j] + " ");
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
- - - - - *
- - - - * *
- - - * * *
- - * * * *
- * * * * *

*/
