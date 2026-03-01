import java.util.Scanner;

class Program31{
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the dimension to print: ");
    int n=sc.nextInt();

    for(int i=0;i<n;i++){
        for(int j=0;j<n;j++){
            if(i==n-1){
                System.out.print("* ");
            }
            else if(j==0 ||j==n-1){
                System.out.print("* ");
            }
            else{
                System.out.print("  ");
            }
        }
        System.out.println();
    }
    sc.close();
    }
}