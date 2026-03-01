//Cross Patterns 
import java.util.Scanner;

class Program20{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();

        int i,j;

        for(i=0;i<n;i++){
            for(j=0;j<n;j++){
                if(i==j){
                    System.out.print("@ ");
                }
                else if((i+j)==n-1){
                    System.out.print("@ ");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
	    sc.close();
   }
}

/*
Enter n: 5
@    @ 
 @  @
  @
 @  @
@    @
*/