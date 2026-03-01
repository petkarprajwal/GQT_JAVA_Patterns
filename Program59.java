class Program59 {

    static void printLetter(char ch, int i, int j, int n) {

        int mid = n / 2;

        switch (ch) {

            // ---------- B ----------
            case 'B':
                if (j==0 ||
                   (i==0 && j<n-1) ||
                   (i==mid && j<n-1) ||
                   (i==n-1 && j<n-1) ||
                   (j==n-1 && i!=0 && i!=mid && i!=n-1))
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

            // ---------- L ----------
            case 'L':
                if (j==0 || i==n-1)
                    System.out.print("* ");
                else System.out.print("  ");
                break;

            // ---------- Y ----------
            case 'Y':
                if ((i<=mid && (i==j || i+j==n-1)) ||
                    (i>mid && j==mid))
                    System.out.print("* ");
                else System.out.print("  ");
                break;
        }
    }

    public static void main(String[] args) {

        String word = "BALLAYYA";   // direct word
        int n = 5;                  // compact size

        for (int i = 0; i < n; i++) {

            for (char ch : word.toCharArray()) {

                for (int j = 0; j < n; j++) {
                    printLetter(ch, i, j, n);
                }

                System.out.print("  "); // space between letters
            }

            System.out.println();
        }
    }
}