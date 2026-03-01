import java.util.Scanner;

class Program55 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter dimension: ");
        int n = sc.nextInt();

        int mid = n / 2;

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {

                // Y pattern condition
                if ((i <= mid && (i == j || i + j == n - 1)) ||
                    (i > mid && j == mid)) {
                    System.out.print("* ");
                } 
                else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }

        sc.close();
    }
}