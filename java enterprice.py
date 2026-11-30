import java.util.ArrayList;
import java.util.Scanner;

// ===== EMPLOYEE CLASS =====
class Employee {
    int id;
    String name;
    String department;
    double salary;

    Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    void display() {
        System.out.println(id + " | " + name + " | " + department + " | Rs." + salary);
    }
}

// ===== PRODUCT CLASS =====
class Product {
    int id;
    String name;
    int quantity;
    double price;

    Product(int id, String name, int quantity, double price) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    void display() {
        System.out.println(id + " | " + name + " | Stock: " + quantity + " | Rs." + price);
    }
}

// ===== SALE CLASS =====
class Sale {
    String productName;
    int quantity;
    double totalAmount;

    Sale(String productName, int quantity, double totalAmount) {
        this.productName = productName;
        this.quantity = quantity;
        this.totalAmount = totalAmount;
    }

    void display() {
        System.out.println(productName + " | Qty: " + quantity + " | Total: Rs." + totalAmount);
    }
}

// ===== ERP SYSTEM - MAIN LOGIC =====
class ERPSystem {
    ArrayList<Employee> employees = new ArrayList<>();
    ArrayList<Product> products = new ArrayList<>();
    ArrayList<Sale> sales = new ArrayList<>();

    void addEmployee(int id, String name, String dept, double salary) {
        employees.add(new Employee(id, name, dept, salary));
        System.out.println("Employee Added Successfully!");
    }

    void viewEmployees() {
        System.out.println("\n--- EMPLOYEE LIST ---");
        if (employees.isEmpty()) System.out.println("No Employees Found");
        for (Employee e : employees) e.display();
    }

    void addProduct(int id, String name, int qty, double price) {
        products.add(new Product(id, name, qty, price));
        System.out.println("Product Added Successfully!");
    }

    void viewProducts() {
        System.out.println("\n--- INVENTORY LIST ---");
        if (products.isEmpty()) System.out.println("No Products Found");
        for (Product p : products) p.display();
    }

    void makeSale(int productId, int qty) {
        for (Product p : products) {
            if (p.id == productId) {
                if (p.quantity < qty) {
                    System.out.println("Error: Insufficient Stock!");
                    return;
                }
                p.quantity = p.quantity - qty;
                double total = qty * p.price;
                sales.add(new Sale(p.name, qty, total));
                System.out.println("Sale Successful! Total: Rs." + total);
                return;
            }
        }
        System.out.println("Product Not Found!");
    }

    void viewSales() {
        System.out.println("\n--- SALES REPORT ---");
        double revenue = 0;
        for (Sale s : sales) {
            s.display();
            revenue += s.totalAmount;
        }
        System.out.println("Total Revenue: Rs." + revenue);
    }
}

// ===== MAIN CLASS =====
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ERPSystem erp = new ERPSystem();

        // Sample Data
        erp.addEmployee(1, "Rahul", "HR", 35000);
        erp.addEmployee(2, "Priya", "Sales", 40000);
        erp.addProduct(101, "Laptop", 10, 55000);
        erp.addProduct(102, "Mouse", 50, 500);

        int choice;
        do {
            System.out.println("\n===== JAVA ERP SYSTEM =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Add Product");
            System.out.println("4. View Products");
            System.out.println("5. Make Sale");
            System.out.println("6. Sales Report");
            System.out.println("0. Exit");
            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("ID: "); int eid = sc.nextInt();
                    System.out.print("Name: "); String ename = sc.next();
                    System.out.print("Dept: "); String dept = sc.next();
                    System.out.print("Salary: "); double sal = sc.nextDouble();
                    erp.addEmployee(eid, ename, dept, sal);
                    break;
                case 2: erp.viewEmployees(); break;
                case 3:
                    System.out.print("ID: "); int pid = sc.nextInt();
                    System.out.print("Name: "); String pname = sc.next();
                    System.out.print("Qty: "); int qty = sc.nextInt();
                    System.out.print("Price: "); double price = sc.nextDouble();
                    erp.addProduct(pid, pname, qty, price);
                    break;
                case 4: erp.viewProducts(); break;
                case 5:
                    System.out.print("Product ID: "); int sid = sc.nextInt();
                    System.out.print("Qty: "); int sqty = sc.nextInt();
                    erp.makeSale(sid, sqty);
                    break;
                case 6: erp.viewSales(); break;
                case 0: System.out.println("Thank You!"); break;
                default: System.out.println("Invalid Choice!");
            }
        } while (choice != 0);
        sc.close();
    }
}
