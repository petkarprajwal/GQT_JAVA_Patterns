class Program60 {

    static void printLetter(char ch, int i, int j, int n) {

        int mid = n / 2;

        switch (ch) {

            // ---------- G ----------
            case 'G':
                if (i==0 || i==n-1 || j==0 ||
                   (i>=mid && j==n-1) ||
                   (i==mid && j>=mid))
                    System.out.print("* ");
                else System.out.print("  ");
                break;

            // ---------- A ----------
            case 'A':
                if ((i==0 && j>0 && j<n-1) ||
                    i==mid ||
                    j==0 ||
                    j==n-1)
                    System.out.print("* ");
                else System.out.print("  ");
                break;

            // ---------- N ----------
            case 'N':
                if (j==0 || j==n-1 || i==j)
                    System.out.print("* ");
                else System.out.print("  ");
                break;

            // ---------- E ----------
            case 'E':
                if (j==0 || i==0 || i==mid || i==n-1)
                    System.out.print("* ");
                else System.out.print("  ");
                break;

            // ---------- S ----------
            case 'S':
                if (i==0 || i==mid || i==n-1 ||
                   (j==0 && i<mid) ||
                   (j==n-1 && i>mid))
                    System.out.print("* ");
                else System.out.print("  ");
                break;

            // ---------- H ----------
            case 'H':
                if (j==0 || j==n-1 || i==mid)
                    System.out.print("* ");
                else System.out.print("  ");
                break;
        }
    }

    public static void main(String[] args) {

        String word = "GANESH";   // direct word
        int n = 5;                // compact height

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