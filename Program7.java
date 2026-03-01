import java.util.Scanner;

class Program7{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of matrix");
        int n=sc.nextInt();
        
        int  a[][]=new int[n][n];
        int count=n*n;
        for(int i=0;i<n;i++){ 
            for(int j=0;j<n;j++){
                a[i][j]=count;
                count--;
            }

        }
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print(a[i][j]+" ");
            }
            System.out.println();
        }
        sc.close();    

    }
}

/*
Enter the size of matrix
5
25 24 23 22 21 
20 19 18 17 16
15 14 13 12 11
10 9 8 7 6
5 4 3 2 1 
*/


