import java.util.Scanner;

class Program33 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the dimension to print: ");
        int n = sc.nextInt();

        int mid = n / 2;   // middle column

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                // top row OR bottom row OR middle column
                if (i == 0 || i == n - 1 || j == mid) {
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