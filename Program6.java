import java.util.Scanner;

class Program6{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of matrix");
        int n=sc.nextInt();
        
        int  a[][]=new int[n][n];
        int count=1;
        for(int i=0;i<n;i++){ 
            for(int j=0;j<n;j++){
                a[i][j]=count;
                count++;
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
1 2 3 4 5 
6 7 8 9 10
11 12 13 14 15
16 17 18 19 20
21 22 23 24 25
*/

