import java.util.Scanner;

int[] queue;      // array-ga queue-ga
int capacity;     // inta element ee la qaadi karo
int front = -1;   // element-ka ugu horreeya
int rear = -1;    // element-ka ugu dambeeya

// ===== 1. Ma madhan yahay? =====
boolean isEmpty() {
    return front == -1;
}

// ===== 2. Ma buuxaa? =====
boolean isFull() {
    return (rear + 1) % capacity == front;
}

// ===== 3. Search: position ama -1 =====
int search(int value) {
    if (isEmpty()) {
        return -1;
    }
    int i = front;
    int position = 1;
    while (true) {
        if (queue[i] == value) {
            return position;
        }
        if (i == rear) {
            return -1;
        }
        i = (i + 1) % capacity;
        position++;
    }
}

// ===== 4. Enqueue: geli element =====
void enqueue(int value) {
    if (isFull()) {
        System.out.println("Error: Queue is full!");
    } else if (search(value) != -1) {   // duplicate lama ogola
        System.out.println("Error: Duplicate value is not allowed!");
    } else {
        if (isEmpty()) {
            front = 0;
        }
        rear = (rear + 1) % capacity;
        queue[rear] = value;
        System.out.println(value + " inserted.");
    }
}

// ===== 5. Dequeue: ka saar element =====
void dequeue() {
    if (isEmpty()) {
        System.out.println("Error: Queue is empty!");
        return;
    }
    System.out.println(queue[front] + " deleted.");
    if (front == rear) {
        front = -1;
        rear = -1;
    } else {
        front = (front + 1) % capacity;
    }
}

// ===== 6. Display: front ilaa rear =====
void display() {
    if (isEmpty()) {
        System.out.println("Queue is empty.");
        return;
    }
    System.out.print("Queue: ");
    int i = front;
    while (i != rear) {
        System.out.print(queue[i] + " ");
        i = (i + 1) % capacity;
    }
    System.out.println(queue[rear]);
}

// ===== 7. Main method =====
void main() {
    Scanner input = new Scanner(System.in);

    // weydii capacity-ga
    do {
        System.out.print("Enter the capacity of the queue: ");
        capacity = input.nextInt();
    } while (capacity <= 0);

    queue = new int[capacity];
    int choice;

    // menu-ga
    do {
        System.out.println("\n1. Insert");
        System.out.println("2. Delete");
        System.out.println("3. Display");
        System.out.println("4. Search");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");
        choice = input.nextInt();

        switch (choice) {
            case 1:
                System.out.print("Enter value: ");
                enqueue(input.nextInt());
                break;
            case 2:
                dequeue();
                break;
            case 3:
                display();
                break;
            case 4:
                System.out.print("Enter value to search: ");
                int value = input.nextInt();
                int position = search(value);
                if (position == -1) {
                    System.out.println(value + " not found.");
                } else {
                    System.out.println(value + " found at position " + position);
                }
                break;
            case 5:
                System.out.println("Goodbye!");
                break;
            default:
                System.out.println("Invalid choice!");
        }
    } while (choice != 5);

    input.close();
}