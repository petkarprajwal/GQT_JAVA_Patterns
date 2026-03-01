class Program57 {

    static void printLetter(char ch,int i,int j,int n){

        int mid=n/2;

        switch(ch){

            case 'Y':
                if((i<=mid && (i==j || i+j==n-1)) ||
                   (i>mid && j==mid))
                    System.out.print("* ");
                else System.out.print("  ");
                break;

            case 'A':
                if((i==0 && j!=0 && j!=n-1) ||
                   i==mid ||
                   (j==0 && i!=0) ||
                   (j==n-1 && i!=0))
                    System.out.print("* ");
                else System.out.print("  ");
                break;

            case 'S':
                if(i==0 || i==mid || i==n-1 ||
                   (j==0 && i<mid) ||
                   (j==n-1 && i>mid))
                    System.out.print("* ");
                else System.out.print("  ");
                break;

            case 'H':
                if(j==0 || j==n-1 || i==mid)
                    System.out.print("* ");
                else System.out.print("  ");
                break;
        }
    }

    public static void main(String[] args){

        String word="YASH";   // DIRECT WORD
        int n=7;

        for(int i=0;i<n;i++){
            for(char ch:word.toCharArray()){
                for(int j=0;j<n;j++){
                    printLetter(ch,i,j,n);
                }
                System.out.print("   ");
            }
            System.out.println();
        }
    }
}