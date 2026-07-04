package week3Project;
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

// Employee Class
class Employee {
    private int id;
    private String name;
    private String department;
    private double salary;

    public Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String toFileString() {
        return id + "," + name + "," + department + "," + salary;
    }

    public void display() {
        System.out.println("------------------------------");
        System.out.println("Employee ID : " + id);
        System.out.println("Name        : " + name);
        System.out.println("Department  : " + department);
        System.out.println("Salary      : " + salary);
    }
}

// Main Class
public class EmployeeManagementSystem {

    static ArrayList<Employee> employees = new ArrayList<>();

    // Add Employee
    public static void addEmployee(Scanner sc) {

        try {
            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Department: ");
            String department = sc.nextLine();

            System.out.print("Enter Salary: ");
            double salary = sc.nextDouble();

            employees.add(new Employee(id, name, department, salary));

            System.out.println("Employee Added Successfully.");

        } catch (Exception e) {
            System.out.println("Invalid Input!");
            sc.nextLine();
        }
    }

    // Display Employees
    public static void displayEmployees() {

        if (employees.isEmpty()) {
            System.out.println("No Employee Records Found.");
            return;
        }

        for (Employee emp : employees) {
            emp.display();
        }
    }

    // Save to File
    public static void saveToFile() {

        try {
            FileWriter fw = new FileWriter("employees.txt");

            for (Employee emp : employees) {
                fw.write(emp.toFileString() + "\n");
            }

            fw.close();
            System.out.println("Employee data saved successfully.");

        } catch (IOException e) {
            System.out.println("Error writing file.");
        }
    }

    // Load from File
    public static void loadFromFile() {

        employees.clear();

        try {
            BufferedReader br = new BufferedReader(new FileReader("employees.txt"));

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                int id = Integer.parseInt(data[0]);
                String name = data[1];
                String department = data[2];
                double salary = Double.parseDouble(data[3]);

                employees.add(new Employee(id, name, department, salary));
            }

            br.close();

            System.out.println("Employee data loaded successfully.");

        } catch (FileNotFoundException e) {
            System.out.println("employees.txt file not found.");
        } catch (IOException e) {
            System.out.println("Error reading file.");
        }
    }

    // Main Method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== Employee Management System =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Display Employees");
            System.out.println("3. Save Employees to File");
            System.out.println("4. Load Employees from File");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice;

            try {
                choice = sc.nextInt();
            } catch (Exception e) {
                System.out.println("Please enter a valid number.");
                sc.nextLine();
                continue;
            }

            switch (choice) {

                case 1:
                    addEmployee(sc);
                    break;

                case 2:
                    displayEmployees();
                    break;

                case 3:
                    saveToFile();
                    break;

                case 4:
                    loadFromFile();
                    break;

                case 5:
                    System.out.println("Thank You!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice.");
            }
        }
    }
}