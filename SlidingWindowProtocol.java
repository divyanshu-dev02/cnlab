import java.util.Scanner;

public class SlidingWindowProtocol {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Window Size: ");
        int w = sc.nextInt();

        System.out.print("Enter number of frames to transmit: ");
        int n = sc.nextInt();

        if (w <= 0 || n < 0) {
            System.out.println("Invalid input");
            return;
        }

        int[] frames = new int[n];

        System.out.println("Enter the " + n + " frames:");
        for (int i = 0; i < n; i++)
            frames[i] = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println("Frame " + frames[i] + " sent.");

            if ((i + 1) % w == 0 || i == n - 1)
                System.out.println("Acknowledgment of above frames received by sender\n");
        }

        sc.close();
    }
}