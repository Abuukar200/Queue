public class Main {

    // Packet Class
    static class Packet {
        private static int nextId = 101;

        String packetId;
        String sourceIP;
        String destinationIP;
        String protocol;

        public Packet(String sourceIP, String destinationIP,
                      String protocol) {

            if (!isValidIPv4(sourceIP) ||
                    !isValidIPv4(destinationIP)) {
                throw new IllegalArgumentException("Invalid IP address!");
            }

            protocol = protocol.toUpperCase();

            if (!protocol.equals("TCP") &&
                    !protocol.equals("UDP") &&
                    !protocol.equals("ICMP")) {
                throw new IllegalArgumentException("Invalid protocol!");
            }

            this.packetId = "P" + nextId++;
            this.sourceIP = sourceIP;
            this.destinationIP = destinationIP;
            this.protocol = protocol;
        }

        // Validate IPv4 Address
        public static boolean isValidIPv4(String ip) {
            String[] parts = ip.split("\\.", -1);

            if (parts.length != 4) {
                return false;
            }

            for (String part : parts) {
                if (part.isEmpty()) {
                    return false;
                }

                try {
                    int number = Integer.parseInt(part);

                    if (number < 0 || number > 255) {
                        return false;
                    }
                } catch (NumberFormatException e) {
                    return false;
                }
            }

            return true;
        }

        public void display() {
            System.out.println(
                    packetId + " | " +
                            sourceIP + " | " +
                            destinationIP + " | " +
                            protocol
            );
        }
    }

    // Circular Array Queue Class
    static class CircularPacketQueue {

        private Packet[] queue;
        private int front;
        private int size;
        private int capacity;

        public CircularPacketQueue() {
            capacity = 4;
            queue = new Packet[capacity];
            front = 0;
            size = 0;
        }

        // Enqueue
        public void enqueue(Packet packet) {

            if (isFull()) {
                expandCapacity();
            }

            int rear = (front + size) % capacity;

            queue[rear] = packet;
            size++;

            System.out.println(packet.packetId + " added.");
        }

        // Dequeue
        public Packet dequeue() {

            if (isEmpty()) {
                System.out.println("Queue is empty!");
                return null;
            }

            Packet removed = queue[front];

            queue[front] = null;
            front = (front + 1) % capacity;
            size--;

            System.out.println(removed.packetId + " removed.");

            return removed;
        }

        // Size
        public int size() {
            return size;
        }

        // Is Empty
        public boolean isEmpty() {
            return size == 0;
        }

        // Is Full
        public boolean isFull() {
            return size == capacity;
        }

        // Rear Index
        public int getRear() {
            if (isEmpty()) {
                return -1;
            }

            return (front + size - 1) % capacity;
        }

        // Expand Capacity
        public void expandCapacity() {

            int newCapacity = capacity * 2;

            Packet[] newQueue = new Packet[newCapacity];

            for (int i = 0; i < size; i++) {
                newQueue[i] = queue[(front + i) % capacity];
            }

            queue = newQueue;
            capacity = newCapacity;
            front = 0;

            System.out.println(
                    "Capacity expanded to: " + capacity
            );
        }

        // Display All
        public void displayAll() {

            if (isEmpty()) {
                System.out.println("Queue is empty!");
                return;
            }

            System.out.println("\nPacket ID | Source IP | Destination IP | Protocol");

            for (int i = 0; i < size; i++) {
                int index = (front + i) % capacity;
                queue[index].display();
            }
        }

        public int getCapacity() {
            return capacity;
        }

        public int getFront() {
            return front;
        }
    }

    // Main Method
    public static void main(String[] args) {

        CircularPacketQueue q = new CircularPacketQueue();

        System.out.println("===== NETWORK PACKET QUEUE =====");

        // Step 1: Empty Queue
        System.out.println("\nSTEP 1: Check Empty Queue");

        System.out.println("Size: " + q.size());
        System.out.println("Is Empty: " + q.isEmpty());

        q.dequeue();

        // Step 2: Enqueue P101-P104
        System.out.println("\nSTEP 2: Enqueue P101-P104");

        q.enqueue(new Packet("192.168.1.10",
                "192.168.1.20", "TCP"));

        q.enqueue(new Packet("192.168.1.11",
                "192.168.1.21", "UDP"));

        q.enqueue(new Packet("192.168.1.12",
                "192.168.1.22", "ICMP"));

        q.enqueue(new Packet("192.168.1.13",
                "192.168.1.23", "TCP"));

        System.out.println("Size: " + q.size());
        System.out.println("Is Full: " + q.isFull());
        System.out.println("Capacity: " + q.getCapacity());

        // Step 3: Dequeue Twice
        System.out.println("\nSTEP 3: Dequeue Twice");

        q.dequeue();
        q.dequeue();

        System.out.println("Size: " + q.size());

        // Step 4: Enqueue P105 and P106
        System.out.println("\nSTEP 4: Enqueue P105 and P106");

        q.enqueue(new Packet("192.168.1.14",
                "192.168.1.24", "UDP"));

        q.enqueue(new Packet("192.168.1.15",
                "192.168.1.25", "TCP"));

        System.out.println("Size: " + q.size());
        System.out.println("Front: " + q.getFront());
        System.out.println("Rear: " + q.getRear());

        // Step 5: Enqueue P107
        System.out.println("\nSTEP 5: Enqueue P107");

        q.enqueue(new Packet("192.168.1.16",
                "192.168.1.26", "ICMP"));

        System.out.println("Size: " + q.size());
        System.out.println("Capacity: " + q.getCapacity());

        // Step 6: Display and Dequeue All
        System.out.println("\nSTEP 6: Display All");

        q.displayAll();

        System.out.println("\nDequeue All Packets:");

        while (!q.isEmpty()) {
            q.dequeue();
        }

        System.out.println("Size: " + q.size());
        System.out.println("Is Empty: " + q.isEmpty());

        // Step 7: Test Expansion Separately
        System.out.println("\nSTEP 7: Separate Expansion Test");

        CircularPacketQueue testQueue =
                new CircularPacketQueue();

        testQueue.enqueue(new Packet("10.0.0.1",
                "10.0.0.2", "TCP"));

        testQueue.enqueue(new Packet("10.0.0.3",
                "10.0.0.4", "UDP"));

        System.out.println("Before Expansion:");
        System.out.println("Capacity: " + testQueue.getCapacity());
        System.out.println("Size: " + testQueue.size());

        testQueue.expandCapacity();

        System.out.println("After Expansion:");
        System.out.println("Capacity: " + testQueue.getCapacity());
        System.out.println("Size: " + testQueue.size());

        testQueue.displayAll();

        System.out.println("\n===== PROGRAM FINISHED =====");
    }
}