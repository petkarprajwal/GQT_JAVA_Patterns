import java.util.Scanner;

class Program14{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of matrix");
        int n=sc.nextInt();
        
        char a[][]=new char[n][n];
        int mid=(0+n)/2;
        for(int i=0;i<n;i++){ 
            for(int j=0;j<n;j++){
                if(j<mid){
                    a[i][j]='*';
                }
                else{
                    a[i][j]='@';
                }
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
Case 1:
Enter the size of matrix
7
* * * @ @ @ @ 
* * * @ @ @ @
* * * @ @ @ @
* * * @ @ @ @
* * * @ @ @ @
* * * @ @ @ @
* * * @ @ @ @

Case 2:
Enter the size of matrix
10
* * * * * @ @ @ @ @ 
* * * * * @ @ @ @ @
* * * * * @ @ @ @ @
* * * * * @ @ @ @ @
* * * * * @ @ @ @ @
* * * * * @ @ @ @ @ 
* * * * * @ @ @ @ @
* * * * * @ @ @ @ @
* * * * * @ @ @ @ @
* * * * * @ @ @ @ @
*/