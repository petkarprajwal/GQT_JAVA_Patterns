import java.util.Scanner;

public class Program29 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of n");
        int n = sc.nextInt();

        for(int i = n-1; i >= 0; i--) {
            for(int j = 0; j < n; j++) {

                if(i == j) {
                    System.out.print("@ ");
                } else {
                    System.out.print(". ");
                }
            }
            System.out.println();
        }

        sc.close();
    }
}

/*
Enter the value of n

6
. . . . . @ 
. . . . @ . 
. . . @ . . 
. . @ . . . 
. @ . . . . 
@ . . . . . 

*/
