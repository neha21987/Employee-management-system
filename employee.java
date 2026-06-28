import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// The Employee class must implement Serializable to be saved to a binary file
class Employee implements Serializable {
    private static final long serialVersionUID = 1L; // Ensures version control during serialization
    
    int id;
    String name;
    float salary;

    public Employee(int id, String name, float salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return id + "\t" + String.format("%-15s", name) + "\t" + String.format("%.2f", salary);
    }
}

public class EmployeeManagementSystem {
    private static final String FILE_NAME = "employee.dat";
    private static final Scanner scanner = new Scanner(System.in);

    // Helper method to read all employees from the file into a list
    @SuppressWarnings("unchecked")
    private static List<Employee> readAllEmployees() {
        List<Employee> list = new ArrayList<>();
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return list;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            list = (List<Employee>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
        return list;
    }

    // Helper method to write the entire list back to the file
    private static void writeAllEmployees(List<Employee> list) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(list);
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }

    public static void addEmployee() {
        List<Employee> list = readAllEmployees();

        System.out.print("Enter ID: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // Clear buffer

        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Salary: ");
        float salary = scanner.nextFloat();
        scanner.nextLine(); // Clear buffer

        list.add(new Employee(id, name, salary));
        writeAllEmployees(list);

        System.out.println("\nEmployee Added Successfully!");
    }

    public static void viewEmployees() {
        List<Employee> list = readAllEmployees();

        if (list.isEmpty()) {
            System.out.println("\nNo Records Found!");
            return;
        }

        System.out.println("\nID\tName\t\tSalary");
        System.out.println("-----------------------------------");
        for (Employee e : list) {
            System.out.println(e);
        }
    }

    public static void searchEmployee() {
        List<Employee> list = readAllEmployees();
        
        System.out.print("Enter Employee ID: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // Clear buffer

        boolean found = false;
        for (Employee e : list) {
            if (e.id == id) {
                System.out.println("\nID: " + e.id + "\nName: " + e.name + "\nSalary: " + String.format("%.2f", e.salary));
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Employee Not Found!");
        }
    }

    public static void updateEmployee() {
        List<Employee> list = readAllEmployees();
        
        System.out.print("Enter Employee ID to Update: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // Clear buffer

        boolean found = false;
        for (Employee e : list) {
            if (e.id == id) {
                System.out.print("Enter New Name: ");
                e.name = scanner.nextLine();

                System.out.print("Enter New Salary: ");
                e.salary = scanner.nextFloat();
                scanner.nextLine(); // Clear buffer

                found = true;
                break;
            }
        }

        if (found) {
            writeAllEmployees(list);
            System.out.println("Employee Updated Successfully!");
        } else {
            System.out.println("Employee Not Found!");
        }
    }

    public static void deleteEmployee() {
        List<Employee> list = readAllEmployees();
        
        System.out.print("Enter Employee ID to Delete: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // Clear buffer

        boolean removed = list.removeIf(e -> e.id == id);

        if (removed) {
            writeAllEmployees(list);
            System.out.println("Employee Deleted Successfully!");
        } else {
            System.out.println("Employee Not Found!");
        }
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== Employee Management System =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid Input! Please enter a number.");
                scanner.nextLine(); // Clear invalid token
                continue;
            }
            int choice = scanner.nextInt();
            scanner.nextLine(); // Clear buffer

            switch (choice) {
                case 1: addEmployee(); break;
                case 2: viewEmployees(); break;
                case 3: searchEmployee(); break;
                case 4: updateEmployee(); break;
                case 5: deleteEmployee(); break;
                case 6: 
                    System.out.println("Thank You!");
                    System.exit(0);
                default: 
                    System.out.println("Invalid Choice!");
            }
        }
    }
}