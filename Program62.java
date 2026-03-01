class Program62 {

    static void printLetter(char ch, int i, int j, int n) {

        int mid = n / 2;

        switch (ch) {

            // ---------- M ----------
            case 'M':
                if (j == 0 || j == n-1 ||
                   (i == j && j <= mid) ||
                   (i + j == n-1 && j >= mid))
                    System.out.print("* ");
                else System.out.print("  ");
                break;

            // ---------- O ----------
            case 'O':
                if ((i == 0 && j > 0 && j < n-1) ||
                    (i == n-1 && j > 0 && j < n-1) ||
                    (j == 0 && i > 0 && i < n-1) ||
                    (j == n-1 && i > 0 && i < n-1))
                    System.out.print("* ");
                else System.out.print("  ");
                break;

            // ---------- D ----------
            case 'D':
                if (j == 0 ||
                   (i == 0 && j < n-1) ||
                   (i == n-1 && j < n-1) ||
                   (j == n-1 && i > 0 && i < n-1))
                    System.out.print("* ");
                else System.out.print("  ");
                break;

            // ---------- I ----------
            case 'I':
                if (i == 0 || i == n-1 || j == mid)
                    System.out.print("* ");
                else System.out.print("  ");
                break;
        }
    }

    public static void main(String[] args) {

        String word = "MODI";   // direct word
        int n = 5;              // 5-row pattern

        for (int i = 0; i < n; i++) {

            for (char ch : word.toCharArray()) {

                for (int j = 0; j < n; j++) {
                    printLetter(ch, i, j, n);
                }

                System.out.print("   "); // spacing between letters
            }

            System.out.println();
        }
    }
}