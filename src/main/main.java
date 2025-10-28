package main;

import config.config;
import java.util.*;

public class main{


    public static void viewCustomers() {
        String query = "SELECT c_id, c_name, c_email FROM customers";
        String[] headers = {"ID", "Name", "Email"};
        String[] cols = {"c_id", "c_name", "c_email"};
        new config().viewRecords(query, headers, cols);
    }

    public static void viewUtilityTypes() {
        String query = "SELECT * FROM utility_types";
        String[] headers = {"ID", "Type", "Description"};
        String[] cols = {"ut_id", "ut_type", "ut_desc"};
        new config().viewRecords(query, headers, cols);
    }

    public static void viewBills() {
    String query = "SELECT b_id, c_name, ut_desc, amount, due_date, " +
                   "CASE WHEN due_date < DATE('now') THEN 'Overdue' ELSE 'Paid' END AS status " +
                   "FROM bills " +
                   "JOIN customers ON bills.c_id = customers.c_id " +
                   "JOIN utility_types ON bills.ut_id = utility_types.ut_id";
    String[] headers = {"ID", "Customer", "Utility", "Amount", "Due Date", "Status"};
    String[] cols = {"b_id", "c_name", "ut_desc", "amount", "due_date", "status"};
    new config().viewRecords(query, headers, cols);
}


    public static void viewPayments() {
        String query = "SELECT p_id, c_name, amount, date_paid " +
                       "FROM payments " +
                       "JOIN customers ON payments.c_id = customers.c_id";
        String[] headers = {"ID", "Customer", "Amount", "Date Paid"};
        String[] cols = {"p_id", "c_name", "amount", "date_paid"};
        new config().viewRecords(query, headers, cols);
    }

    public static void main(String[] args) {
        config db = new config();
        db.connectDB();
        Scanner sc = new Scanner(System.in);
        char cont;

        do {
            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. Register Customer");
            System.out.println("2. Create Bill");
            System.out.println("3. Choose Utility Bill Type");
            System.out.println("4. View Bills");
            System.out.println("5. View Payments");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1: // Register customer
                    System.out.print("Enter name: ");
                    sc.nextLine();
                    String name = sc.nextLine();
                    System.out.print("Enter email: ");
                    String email = sc.nextLine();
                    String regSql = "INSERT INTO customers(c_name, c_email) VALUES (?, ?)";
                    db.addRecord(regSql, name, email);
                    System.out.println("Customer registered successfully!");
                    break;

                case 2: // Create Bill
                    System.out.print("Enter customer ID: ");
                    int custId = sc.nextInt();
                    System.out.print("Enter utility type ID (e.g., 1 for Water, 2 for Electricity, 3 for Wi-Fi): ");
                    int utId = sc.nextInt();
                    System.out.print("Enter bill amount: ");
                    double amount = sc.nextDouble();
                    System.out.print("Enter due date (YYYY-MM-DD): ");
                    String dueDate = sc.next();
                    String billSql = "INSERT INTO bills(c_id, ut_id, amount, due_date) VALUES (?, ?, ?, ?)";
                    db.addRecord(billSql, custId, utId, amount, dueDate);
                    System.out.println("Bill created successfully!");
                    break;

                case 3: // Choose Utility Bill Type
                    chooseUtilityBillType(db, sc);
                    break;

                case 4: viewBills(); break;
                case 5: viewPayments(); break;
                case 0: System.exit(0); break;
                default: System.out.println("Invalid choice!");
            }

            System.out.print("\nDo you want to continue? (Y/N): ");
            cont = sc.next().charAt(0);

        } while (cont == 'Y' || cont == 'y');

        System.out.println("Program Ended. Goodbye!");
    }

    // ===================== BILL TYPE SELECTION ===========================
    public static void chooseUtilityBillType(config db, Scanner sc) {
        int billChoice;
        do {
            System.out.println("\n--- CHOOSE BILL TYPE ---");
            System.out.println("1. Water Bill");
            System.out.println("2. Electricity Bill");
            System.out.println("3. Wi-Fi Bill");
            System.out.println("0. Back");
            System.out.print("Enter choice: ");
            billChoice = sc.nextInt();

            switch (billChoice) {
                case 1:
                    System.out.print("Enter customer ID: ");
                    int custIdWater = sc.nextInt();
                    System.out.print("Enter bill amount for Water: ");
                    double waterAmount = sc.nextDouble();
                    System.out.print("Enter due date for Water bill (YYYY-MM-DD): ");
                    String waterDueDate = sc.next();
                    db.addRecord("INSERT INTO bills(c_id, ut_id, amount, due_date) VALUES (?, 1, ?, ?)", custIdWater, waterAmount, waterDueDate);
                    System.out.println("Water bill created successfully!");
                    break;

                case 2:
                    System.out.print("Enter customer ID: ");
                    int custIdElectricity = sc.nextInt();
                    System.out.print("Enter bill amount for Electricity: ");
                    double electricityAmount = sc.nextDouble();
                    System.out.print("Enter due date for Electricity bill (YYYY-MM-DD): ");
                    String electricityDueDate = sc.next();
                    db.addRecord("INSERT INTO bills(c_id, ut_id, amount, due_date) VALUES (?, 2, ?, ?)", custIdElectricity, electricityAmount, electricityDueDate);
                    System.out.println("Electricity bill created successfully!");
                    break;

                case 3:
                    System.out.print("Enter customer ID: ");
                    int custIdWifi = sc.nextInt();
                    System.out.print("Enter bill amount for Wi-Fi: ");
                    double wifiAmount = sc.nextDouble();
                    System.out.print("Enter due date for Wi-Fi bill (YYYY-MM-DD): ");
                    String wifiDueDate = sc.next();
                    db.addRecord("INSERT INTO bills(c_id, ut_id, amount, due_date) VALUES (?, 3, ?, ?)", custIdWifi, wifiAmount, wifiDueDate);
                    System.out.println("Wi-Fi bill created successfully!");
                    break;

                case 0: return;
                default: System.out.println("Invalid choice!");
            }
        } while (billChoice != 0);
    }

    // ===================== UTILITY TYPE CRUD ===========================
    public static void manageUtilityTypes(config db, Scanner sc) {
        int choice;
        do {
            System.out.println("\n--- MANAGE UTILITY TYPES ---");
            System.out.println("1. Add Utility Type");
            System.out.println("2. View Utility Types");
            System.out.println("3. Update Utility Type");
            System.out.println("4. Delete Utility Type");
            System.out.println("0. Back");
            System.out.print("Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    sc.nextLine();
                    System.out.print("Enter utility type (e.g., Water, Electricity): ");
                    String type = sc.nextLine();
                    System.out.print("Enter description: ");
                    String desc = sc.nextLine();
                    db.addRecord("INSERT INTO utility_types(ut_type, ut_desc) VALUES (?, ?)", type, desc);
                    break;

                case 2: viewUtilityTypes(); break;

                case 3:
                    System.out.print("Enter Utility Type ID to update: ");
                    int utId = sc.nextInt(); sc.nextLine();
                    System.out.print("New type: ");
                    String newType = sc.nextLine();
                    System.out.print("New description: ");
                    String newDesc = sc.nextLine();
                    db.updateRecord("UPDATE utility_types SET ut_type = ?, ut_desc = ? WHERE ut_id = ?", newType, newDesc, utId);
                    break;

                case 4:
                    System.out.print("Enter Utility Type ID to delete: ");
                    int delId = sc.nextInt();
                    db.deleteRecord("DELETE FROM utility_types WHERE ut_id = ?", delId);
                    break;

                case 0: return;
                default: System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }

    // ===================== PAYMENT CRUD ===========================
    public static void managePayments(config db, Scanner sc) {
        int choice;
        do {
            System.out.println("\n--- MANAGE PAYMENTS ---");
            System.out.println("1. Add Payment");
            System.out.println("2. View Payments");
            System.out.println("0. Back");
            System.out.print("Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter customer ID: ");
                    int custId = sc.nextInt();
                    System.out.print("Enter payment amount: ");
                    double amt = sc.nextDouble();
                    String paymentSql = "INSERT INTO payments(c_id, amount) VALUES (?, ?)";
                    db.addRecord(paymentSql, custId, amt);
                    break;

                case 2: viewPayments(); break;

                case 0: return;
                default: System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }
}
