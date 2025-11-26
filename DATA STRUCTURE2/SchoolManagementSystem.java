import java.util.*;

public class SchoolManagementSystem {

    // 1. Course Scheduling  using Queue
    static class CourseQueue {
        private String[] queue = new String[100];
        private int front = 0, rear = 0, size = 0;
        //add studentid and name inn our queue
        public void enqueue(String studentname,String studentId, String course) {
            if (size == 100) {
                System.out.println("Queue full!");
                return;
            }
            queue[rear] = studentname+"-"+studentId + " - " + course;
            rear = (rear + 1) % 100;
            size++;
        }
        //remove studentid and name and course
        public void dequeue() {
            if (size == 0) {
                System.out.println("Queue empty!");
                return;
            }
            System.out.println("Dequeued: " + queue[front]);
            front = (front + 1) % 100;
            size--;
        }
        //method/function to display id,name,course
        public void display() {
            System.out.println("Course Queue:");
            for (int i = 0; i < size; i++) {
                int idx = (front + i) % 100;
                System.out.println((i+1) + ". " + queue[idx]);
            }
        }
    }

    // 2. Fee Tracking using  TreeMap .
    static TreeMap<String, Double> feeRecords = new TreeMap<>();

    public static void addFee(String studentId, double amount) {
        feeRecords.put(studentId, feeRecords.getOrDefault(studentId, 0.0) + amount);
        System.out.println("Added fee: " + studentId + " - $" + amount);
    }

    public static void displayFees() {
        System.out.println("Fee Records:");
        for (Map.Entry<String, Double> entry : feeRecords.entrySet()) {
            System.out.println(entry.getKey() + " - $" + entry.getValue());
        }
    }

    // 3. Library System - Stack
    static Stack<String> libraryStack = new Stack<>();

    public static void addBook(String isbn, String title) {
        libraryStack.push(title + " (" + isbn + ")");
        System.out.println("Added book: " + title);
    }

    public static void removeBook() {
        if (libraryStack.isEmpty()) {
            System.out.println("No books in library!");
            return;
        }
        System.out.println("Removed book: " + libraryStack.pop());
    }

    // 4. Performance Analytics - PriorityQueue (Max Heap)
    static class StudentGrade {
        String studentId;
        int grade;

        StudentGrade(String studentId, int grade) {
            this.studentId = studentId;
            this.grade = grade;
        }
    }

    static PriorityQueue<StudentGrade> gradeHeap =
            new PriorityQueue<>((a, b) -> b.grade - a.grade);

    public static void addGrade(String studentId, int grade) {
        gradeHeap.add(new StudentGrade(studentId, grade));
        System.out.println("Added grade for " + studentId + ": " + grade);
    }

    public static void displayTopPerformers() {
        System.out.println("Top Performers:");
        PriorityQueue<StudentGrade> temp = new PriorityQueue<>(gradeHeap);
        for (int i = 0; i < 3 && !temp.isEmpty(); i++) {
            StudentGrade sg = temp.poll();
            System.out.println((i+1) + ". " + sg.studentId + " - " + sg.grade);
        }
    }

    public static void main(String[] args) {
        CourseQueue courseQueue = new CourseQueue();
        Scanner scanner = new Scanner(System.in);
        int choice;

        System.out.println("===MERU SCHOOL MANAGEMENT SYSTEM ===\n");
//we used blackets to show the methode used in all the operations
        do {
            System.out.println("\n1. Course Registration (Queue)");
            System.out.println("2. Fee Payment (BST)");
            System.out.println("3. Library Management (Stack)");
            System.out.println("4. Performance Analytics (Heap)");
            System.out.println("5. Display All Data");
            System.out.println("6. Exit");
            System.out.print("Choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch(choice) {
                //when users press one  he/she is asked to inpute id name and course undertaken
                case 1:
                    System.out.print("Enter your name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter Student ID: ");
                    String studentId = scanner.nextLine();
                    System.out.print("Enter Course undertaken: ");
                    String course = scanner.nextLine();
                    courseQueue.enqueue(name, studentId, course);  // FIXED: Added 'name' parameter
                    break;
//when the user press 2 for fee
                case 2:
                    System.out.print("Enter Student ID: ");
                    studentId = scanner.nextLine();
                    System.out.print("Enter Fee Amount: ");
                    double amount = scanner.nextDouble();
                    addFee(studentId, amount);
                    break;
//when the user press 3 he/she goes to the lib
                case 3:
                    System.out.print("Enter the book number(ISBN) of book you want : ");
                    String isbn = scanner.nextLine();
                    System.out.print("Enter Book Title: ");
                    String title = scanner.nextLine();
                    addBook(isbn, title);
                    break;
//to save the student grade in integer form
                case 4:
                    System.out.print("Enter Student ID: ");
                    studentId = scanner.nextLine();
                    System.out.print("Enter Grade: ");
                    int grade = scanner.nextInt();
                    addGrade(studentId, grade);
                    break;
//5 to display everything
                case 5:
                    courseQueue.display();
                    displayFees();
                    System.out.println("\nLibrary Books:");
                    libraryStack.forEach(System.out::println);
                    displayTopPerformers();
                    break;
//6 to exit byee
                case 6:
                    System.out.println("before you go will you go,how will you rate " +
                            "our work from one to ten!");
                    int num=scanner.nextInt();
                    if(num<=10&&num>=5){
                        System.out.println("thank you ,we tried our best 😊!");
                    } else if (num<=4&&num>=1) {
                        System.out.println("waaah !,mkuu ata 5 uezi tupatia?");

                    }
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 6);

        scanner.close();
    }
}