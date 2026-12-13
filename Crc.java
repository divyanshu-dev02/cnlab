import java.util.Scanner;

class Crc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of data bits:");
        int n = sc.nextInt();
        int[] data = new int[n];

        System.out.println("Enter data bits:");
        for (int i = 0; i < n; i++)
            data[i] = sc.nextInt();

        System.out.println("Enter number of divisor bits:");
        int m = sc.nextInt();
        int[] divisor = new int[m];

        System.out.println("Enter divisor bits:");
        for (int i = 0; i < m; i++)
            divisor[i] = sc.nextInt();

        int len = n + m - 1;
        int[] crc = new int[len];

        for (int i = 0; i < n; i++)
            crc[i] = data[i];

        System.out.print("Dividend: ");
        print(crc);

        int[] rem = divide(crc.clone(), divisor);

        for (int i = 0; i < len; i++)
            crc[i] ^= rem[i];

        System.out.print("CRC code: ");
        print(crc);

        System.out.println("Enter received CRC code:");
        for (int i = 0; i < len; i++)
            crc[i] = sc.nextInt();

        rem = divide(crc, divisor);

        for (int bit : rem) {
            if (bit != 0) {
                System.out.println("Error");
                return;
            }
        }

        System.out.println("No Error");
    }

    static int[] divide(int[] rem, int[] divisor) {
        for (int i = 0; i <= rem.length - divisor.length; i++) {
            if (rem[i] == 1) {
                for (int j = 0; j < divisor.length; j++)
                    rem[i + j] ^= divisor[j];
            }
        }
        return rem;
    }

    static void print(int[] arr) {
        for (int bit : arr)
            System.out.print(bit);
        System.out.println();
    }
}