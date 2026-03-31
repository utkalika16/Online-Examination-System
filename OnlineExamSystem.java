package hackathon;

import java.io.*;
import java.util.Scanner;

class OnlineExamSystem {

    // ===== NODE =====
    static class Node {
        int studentId, examId, score, time, priority;
        String answers, name;
        Node next;

        Node(int sid, int eid, String ans, int sc, int t, int p, String n) {
            studentId = sid;
            examId = eid;
            answers = ans;
            score = sc;
            time = t;
            priority = p;
            name = n;
            next = null;
        }
    }

    static Node head = null;

    // STACK
    static Node[] stack = new Node[100];
    static int top = -1;

    // QUEUE
    static Node[] queue = new Node[100];
    static int front = -1, rear = -1;

    // CIRCULAR QUEUE
    static Node[] cqueue = new Node[100];
    static int cfront = -1, crear = -1;

    // HASH TABLE
    static Node[] hashTable = new Node[10];

    static final String FILE = "src/hackathon/exam.txt";

    // ===== PRINT =====
    static void printNode(Node temp) {
        System.out.println(
                "Student ID: " + temp.studentId +
                " | Name: " + temp.name +
                " | Exam ID: " + temp.examId +
                " | Score: " + temp.score +
                " | Time: " + temp.time +
                " | Priority: " + temp.priority +
                " | Answers: " + temp.answers
        );
    }

    // ===== INSERT =====
    static void insert(int sid, int eid, String ans, int sc, int t, int p, String name) {
        Node newNode = new Node(sid, eid, ans, sc, t, p, name);

        if (head == null) head = newNode;
        else {
            Node temp = head;
            while (temp.next != null) temp = temp.next;
            temp.next = newNode;
        }

        stack[++top] = newNode;
        System.out.println("Record Added!");
    }

    // ===== DISPLAY =====
    static void display() {
        if (head == null) {
            System.out.println("No records.");
            return;
        }

        Node temp = head;
        System.out.println("\n===== STUDENT RECORDS =====");

        while (temp != null) {
            printNode(temp);
            System.out.println("----------------------------");
            temp = temp.next;
        }
    }

    // ===== LINEAR SEARCH =====
    static void searchByName(String name) {
        Node temp = head;

        while (temp != null) {
            if (temp.name.equalsIgnoreCase(name)) {
                System.out.println("Found:");
                printNode(temp);
                return;
            }
            temp = temp.next;
        }

        System.out.println("Not Found");
    }

    // ===== BINARY SEARCH =====
    static Node binarySearchById(int id) {
        int size = 0;
        Node temp = head;
        while (temp != null) {
            size++; 
            temp = temp.next;
        }

        Node[] arr = new Node[size];
        temp = head;
        int i = 0;
        while (temp != null) {
            arr[i++] = temp; 
            temp = temp.next;
        }

        int low = 0, high = size - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid].studentId == id)
            	return arr[mid];
            else if (arr[mid].studentId < id)
            	low = mid + 1;
            else 
            	high = mid - 1;
        }
        return null;
    }

    // ===== BUBBLE SORT =====
    static void bubbleSort(String field) {
        boolean swapped;
        do {
            swapped = false;
            Node temp = head;
            while (temp != null && temp.next != null) {
                boolean cond = false;

                if (field.equals("time") && temp.time > temp.next.time)
                    cond = true;
                if (field.equals("priority") && temp.priority > temp.next.priority)
                    cond = true;
                if (field.equals("id") && temp.studentId > temp.next.studentId)
                    cond = true;

                if (cond) {
                    swap(temp, temp.next);
                    swapped = true;
                }
                temp = temp.next;
            }
        } while (swapped);
    }

    // ===== INSERTION SORT =====
    static void insertionSort(String field) {
        Node sorted = null;
        Node current = head;

        while (current != null) {
            Node next = current.next;

            if (sorted == null || compare(sorted, current, field)) {
                current.next = sorted;
                sorted = current;
            } else {
                Node temp = sorted;
                while (temp.next != null && !compare(temp.next, current, field)) {
                    temp = temp.next;
                }
                current.next = temp.next;
                temp.next = current;
            }

            current = next;
        }

        head = sorted;
    }

    // ===== QUICK SORT =====
    static Node quickSort(Node start, Node end, String field) {
        if (start == null || start == end || start.next == end) return start;

        Node pivot = start, prev = start, curr = start.next;
        while (curr != end) {
            if (compare(curr, pivot, field)) {
                prev = prev.next;
                swap(prev, curr);
            }
            curr = curr.next;
        }
        swap(pivot, prev);

        quickSort(start, prev, field);
        quickSort(prev.next, end, field);
        return start;
    }

    // ===== COMPARE =====
    static boolean compare(Node a, Node b, String field) {
        if (field.equals("time")) 
        	return a.time >= b.time;
        if (field.equals("priority")) 
        	return a.priority >= b.priority;
        if (field.equals("id")) 
        	return a.studentId >= b.studentId;
        return false;
    }

    static void swap(Node a, Node b) {
        int t;
        String s;

        t = a.studentId; 
        a.studentId = b.studentId;
        b.studentId = t;
        
        t = a.examId; 
        a.examId = b.examId; 
        b.examId = t;
        
        t = a.score; 
        a.score = b.score; 
        b.score = t;
        
        t = a.time; 
        a.time = b.time; 
        b.time = t;
        
        t = a.priority; 
        a.priority = b.priority; 
        b.priority = t;

        s = a.name; 
        a.name = b.name; 
        b.name = s;
        
        s = a.answers; 
        a.answers = b.answers; 
        b.answers = s;
    }

    // ===== QUEUE =====
    static void fillQueue() {
        Node temp = head;
        while (temp != null) {
            if (rear == 99) break;
            if (front == -1) 
            	front = 0;
            queue[++rear] = temp;
            temp = temp.next;
        }
    }

    static void dequeue() {
        if (front == -1 || front > rear) {
            System.out.println("Queue Empty");
            return;
        }
        System.out.println("Processed:");
        printNode(queue[front++]);
    }

    // ===== CIRCULAR QUEUE =====
    static void fillCQueue() {
        Node temp = head;
        while (temp != null) {
            if ((crear + 1) % 100 == cfront) break;
            if (cfront == -1) cfront = 0;
            crear = (crear + 1) % 100;
            cqueue[crear] = temp;
            temp = temp.next;
        }
    }

    static void cdequeue() {
        if (cfront == -1) {
            System.out.println("CQueue Empty");
            return;
        }
        System.out.println("Processed:");
        printNode(cqueue[cfront]);

        if (cfront == crear) 
        	cfront = crear = -1;
        else 
        	cfront = (cfront + 1) % 100;
    }

    // ===== PRIORITY =====
    static void processPriority() {
        Node temp = head, max = null;

        while (temp != null) {
            if (max == null || temp.priority > max.priority)
                max = temp;
            temp = temp.next;
        }

        if (max != null) {
            System.out.println("Highest Priority:");
            printNode(max);
        }
    }

    // ===== UNDO =====
    static void undo() {
        if (top == -1) {
            System.out.println("Nothing to undo");
            return;
        }

        Node last = stack[top--];

        if (head == last) {
            head = head.next;
        } else {
            Node temp = head;
            while (temp.next != last)
                temp = temp.next;
            temp.next = last.next;
        }

        System.out.println("Last record removed:");
        printNode(last);
    }

    // ===== HASH =====
    static int hash(int key) { return key % 10; }

    static void buildHash() {
        for (int i = 0; i < 10; i++)
            hashTable[i] = null;

        Node temp = head;
        while (temp != null) {
            int i = hash(temp.studentId);
            while (hashTable[i] != null)
                i = (i + 1) % 10;
            hashTable[i] = temp;
            temp = temp.next;
        }
    }

    static void searchHash(int key) {
        int i = hash(key);
        int start = i;

        while (hashTable[i] != null) {
            if (hashTable[i].studentId == key) {
                System.out.println("Found in Hash:");
                printNode(hashTable[i]);
                return;
            }
            i = (i + 1) % 10;
            if (i == start) break;
        }

        System.out.println("Not Found");
    }

    // ===== FILE =====
    static void save() {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(FILE));
            Node temp = head;

            while (temp != null) {
                bw.write(temp.studentId + "," + temp.examId + "," + temp.answers + "," +
                        temp.score + "," + temp.time + "," + temp.priority + "," + temp.name);
                bw.newLine();
                temp = temp.next;
            }

            bw.close();
        } catch (Exception e) {
            System.out.println("Error saving");
        }
    }

    static void load() {
        try {
            BufferedReader br = new BufferedReader(new FileReader(FILE));
            String line;

            while ((line = br.readLine()) != null) {
                String[] d = line.split(",");
                insert(Integer.parseInt(d[0]), Integer.parseInt(d[1]), d[2],
                        Integer.parseInt(d[3]), Integer.parseInt(d[4]),
                        Integer.parseInt(d[5]), d[6]);
            }

            br.close();
        } catch (Exception e) {
            System.out.println("No previous data");
        }
    }

    // ===== MAIN =====
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        load();

        while (true) {
            System.out.println("\n1.Add\n2.Display\n3.Search Name\n4.Search ID\n5.Sort\n6.Queue\n7.CQueue\n8.Priority\n9.Undo\n10.Hash\n11.Save and Exit");
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("ID: "); 
                    int id = sc.nextInt();
                    System.out.print("ExamID: "); 
                    int eid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Answers: "); 
                    String ans = sc.nextLine();
                    System.out.print("Score: "); 
                    int sc1 = sc.nextInt();
                    System.out.print("Time: "); 
                    int t = sc.nextInt();
                    System.out.print("Priority: "); 
                    int p = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Name: "); 
                    String name = sc.nextLine();
                    insert(id, eid, ans, sc1, t, p, name);
                    break;

                case 2: 
                	display();
                	break;

                case 3:
                    System.out.print("Name: ");
                    searchByName(sc.next());
                    break;

                case 4:
                    System.out.print("ID: ");
                    bubbleSort("id");
                    Node f = binarySearchById(sc.nextInt());
                    if (f != null) 
                    	printNode(f);
                    else 
                    	System.out.println("Not Found");
                    break;

                case 5:
                    System.out.println("Sort by: 1.Time 2.Priority 3.ID");
                    int s = sc.nextInt();
                    String field = (s == 1) ? "time" : (s == 2) ? "priority" : "id";

                    System.out.println("Choose Sorting Method:");
                    System.out.println("1. Bubble Sort");
                    System.out.println("2. Insertion Sort");
                    System.out.println("3. Quick Sort");

                    int method = sc.nextInt();

                    if (method == 1) {
                        bubbleSort(field);
                        System.out.println("Sorted using Bubble Sort!");
                    } 
                    else if (method == 2) {
                        insertionSort(field);
                        System.out.println("Sorted using Insertion Sort!");
                    } 
                    else if (method == 3) {
                        head = quickSort(head, null, field);
                        System.out.println("Sorted using Quick Sort!");
                    } 
                    else {
                        System.out.println("Invalid choice!");
                    }
                    break;

                case 6:
                    fillQueue();
                    dequeue();
                    break;

                case 7:
                    fillCQueue();
                    cdequeue();
                    break;

                case 8: processPriority(); break;
                case 9: undo(); break;

                case 10:
                    buildHash();
                    System.out.print("ID: ");
                    searchHash(sc.nextInt());
                    break;

                case 11:
                    save();
                    sc.close();
                    return;
            }
        }
    }
}
