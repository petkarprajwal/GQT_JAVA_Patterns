class Program58{

    static void printLetter(char ch, int i, int j, int n) {

        int mid = n / 2;

        switch (ch) {

            // R
            case 'R':
                if (j==0 ||
                   (i==0 && j<n-1) ||
                   (i==mid && j<n-1) ||
                   (j==n-1 && i>0 && i<mid) ||
                   (i-j==1))
                    System.out.print("* ");
                else System.out.print("  ");
                break;

            // A
            case 'A':
                if ((i==0 && j>0 && j<n-1) ||
                    i==mid ||
                    j==0 ||
                    j==n-1)
                    System.out.print("* ");
                else System.out.print("  ");
                break;

            // J
            case 'J':
                if (i==0 ||
                    j==mid ||
                    (i==n-1 && j<=mid) ||
                    (j==0 && i>=mid))
                    System.out.print("* ");
                else System.out.print("  ");
                break;

            // N
            case 'N':
                if (j==0 || j==n-1 || i==j)
                    System.out.print("* ");
                else System.out.print("  ");
                break;

            // I
            case 'I':
                if (i==0 || i==n-1 || j==mid)
                    System.out.print("* ");
                else System.out.print("  ");
                break;

            // K
            case 'K':
                if (j==0 || i+j==mid+1 || i-j==1)
                    System.out.print("* ");
                else System.out.print("  ");
                break;

            // T
            case 'T':
                if (i==0 || j==mid)
                    System.out.print("* ");
                else System.out.print("  ");
                break;

            // H
            case 'H':
                if (j==0 || j==n-1 || i==mid)
                    System.out.print("* ");
                else System.out.print("  ");
                break;
        }
    }

    public static void main(String[] args) {

        String word = "RAJANIKANTH";
        int n = 4;   // ✅ only 4 rows

        for(int i=0;i<n;i++){

            for(char ch : word.toCharArray()){

                for(int j=0;j<n;j++){
                    printLetter(ch,i,j,n);
                }

                System.out.print("  "); // space between letters
            }

            System.out.println();
        }
    }
}