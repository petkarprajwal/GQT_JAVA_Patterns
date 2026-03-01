import java.util.Scanner;

class Program17 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();

        for(int i = 0; i < n; i++) {

            // print dashes
            for(int j = 0; j < n - i - 1; j++) {
                System.out.print("- ");
            }

            // print stars (constant count)
            for(int k = 0; k < n; k++) {
                System.out.print("* ");
            }

            System.out.println();
        }

        sc.close();
    }
}

/*
Enter n: 3
- - * * * 
- * * *
* * *

*/
/*
Enter n: 8
- - - - - - - * * * * * * * * 
- - - - - - * * * * * * * * 
- - - - - * * * * * * * * 
- - - - * * * * * * * * 
- - - * * * * * * * * 
- - * * * * * * * * 
- * * * * * * * * 
* * * * * * * * 

*/
