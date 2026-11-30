import java.util.*;

public class ERPSystem {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<String> employees = new ArrayList<>();
    static ArrayList<String> products = new ArrayList<>();
    static ArrayList<Integer> stock = new ArrayList<>();

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== JAVA ERP SYSTEM =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Add Product");
            System.out.println("4. View Products");
            System.out.println("5. Update Stock");
            System.out.println("6. Sales Management");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addEmployee();
                    break;

                case 2:
                    viewEmployees();
                    break;

                case 3:
                    addProduct();
                    break;

                case 4:
                    viewProducts();
                    break;

                case 5:
                    updateStock();
                    break;

                case 6:
                    sales();
                    break;

                case 7:
                    System.out.println("Thank you for using ERP!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    static void addEmployee() {
        System.out.print("Enter employee name: ");
        String name = sc.nextLine();

        employees.add(name);

        System.out.println("Employee added successfully!");
    }

    static void viewEmployees() {
        System.out.println("\nEmployee List:");

        for (String emp : employees) {
            System.out.println(emp);
        }
    }

    static void addProduct() {
        System.out.print("Enter product name: ");
        String name = sc.nextLine();

        System.out.print("Enter stock quantity: ");
        int quantity = sc.nextInt();

        products.add(name);
        stock.add(quantity);

        System.out.println("Product added successfully!");
    }

    static void viewProducts() {
        System.out.println("\nProduct Inventory:");

        for (int i = 0; i < products.size(); i++) {
            System.out.println(
                products.get(i) + " - Stock: " + stock.get(i)
            );
        }
    }

    static void updateStock() {
        viewProducts();

        System.out.print("Enter product number: ");
        int index = sc.nextInt() - 1;

        if (index >= 0 && index < products.size()) {
            System.out.print("Enter new stock quantity: ");
            int quantity = sc.nextInt();

            stock.set(index, quantity);

            System.out.println("Stock updated successfully!");
        } else {
            System.out.println("Invalid product number!");
        }
    }

    static void sales() {
        viewProducts();

        System.out.print("Enter product number: ");
        int index = sc.nextInt() - 1;

        if (index >= 0 && index < products.size()) {

            System.out.print("Enter quantity sold: ");
            int quantity = sc.nextInt();

            if (quantity > 0 && quantity <= stock.get(index)) {

                stock.set(index, stock.get(index) - quantity);

                System.out.println("Sale completed successfully!");
                System.out.println("Remaining Stock: " + stock.get(index));

            } else {
                System.out.println("Insufficient stock!");
            }

        } else {
            System.out.println("Invalid product number!");
        }
    }
}
