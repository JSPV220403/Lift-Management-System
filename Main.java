import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        LiftManagementSystem liftSystem = new LiftManagementSystem();
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            System.out.println("\nLift Management System");
            System.out.println("1. Display Lift Positions");
            System.out.println("2. Request Lift");
            System.out.println("3. Mark Lift for Maintenance");
            System.out.println("4. Make Lift Operational");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            
            int choice = scanner.nextInt();
            
            switch (choice) {
                case 1:
                    liftSystem.displayLiftPositions();
                    break;
                    
                case 2:
                    System.out.print("Enter source floor: ");
                    int sourceFloor = scanner.nextInt();
                    System.out.print("Enter destination floor: ");
                    int destinationFloor = scanner.nextInt();
                    System.out.print("Enter number of people: ");
                    int numPeople = scanner.nextInt();
                    liftSystem.assignLift(sourceFloor, destinationFloor, numPeople);
                    break;
                    
                case 3:
                    System.out.print("Enter lift name (L1,L2,L3,L4,L5): ");
                    String liftName = scanner.next().toUpperCase();
                    liftSystem.setLiftMaintenance(liftName, true);
                    break;
                    
                case 4:
                    System.out.print("Enter lift name (L1,L2,L3,L4,L5): ");
                    liftName = scanner.next().toUpperCase();
                    liftSystem.setLiftMaintenance(liftName, false);
                    break;
                    
                case 5:
                    System.out.println("Thank you for using Lift Management System!");
                    scanner.close();
                    System.exit(0);
                    break;
                    
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
} 