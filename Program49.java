import java.util.Scanner;

class Program49{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the dimension to print: ");
        int n = sc.nextInt();

        int mid = n / 2;   // middle column

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                
                if ((i==0 && j!=0 && j!=n-1) ||(i==n-1 && j!=0 && j!=n-1) ||
                (j==0 && i!=0 && i!=n-1) ||(j==n-1 && i!=0 && i!=n-1) ||
                (i==j && i>=mid)) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }

        sc.close();
    }
}