import java.util.Scanner;

class LeakyBucketQueue {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        int[] queue = new int[5];
        int rear = 0;

        System.out.print("Enter the number of packets to send: ");
        int n = sc.nextInt();

        // Insert packets
        for (int i = 0; i < n; i++) {
            System.out.print("Enter packet " + (i + 1) + ": ");
            int packet = sc.nextInt();

            if (rear == queue.length)
                System.out.println("Queue is full! Packet " + packet + " is lost.");
            else
                queue[rear++] = packet;
        }

        // Leak packets
        if (rear == 0)
            System.out.println("Queue is empty!");
        else {
            System.out.println("Leaking packets...");

            for (int i = 0; i < rear; i++) {
                Thread.sleep(1000);
                System.out.println("Leaked Packet: " + queue[i]);
            }
        }

        sc.close();
    }
}