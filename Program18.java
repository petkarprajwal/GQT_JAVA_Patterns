import java.util.Scanner;

class Program18{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();

        int i,j,k;

        for(i=0;i<n;i++){
            for(j=0;j<i;j++){
                System.out.print("- ");
            }
            for(k=0;k<n;k++){
                    System.out.print("* ");
            }
            System.out.println();
        }
        sc.close();
    }
}

/*
Enter n: 4
* * * * 
- * * * *
- - * * * *
- - - * * * *

*/