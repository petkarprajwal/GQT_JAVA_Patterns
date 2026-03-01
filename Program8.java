import java.util.Scanner;

class Program8{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of matrix");
        int n=sc.nextInt();
        
        int  a[][]=new int[n][n];
        int count=1;
        for(int i=0;i<n;i++){ 
            for(int j=0;j<n;j++){
                a[j][i]=count;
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
1 6 11 16 21 
2 7 12 17 22
3 8 13 18 23
4 9 14 19 24
5 10 15 20 25
*/