import java.util.*;

public class Main {
    public static void main(String[] args){
        InventoryManager manager=new InventoryManager();
        Scanner sc=new Scanner(System.in);
        
        int choice;

        do{
            System.out.println("\n==== INVENTORY MENU ====");
            System.out.println("1. Add Product");
            System.out.println("2. Search Product");
            System.out.println("3. Delete Product");
            System.out.println("4. Update Quantity");
            System.out.println("5. Display All Products");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch(choice){
                case 1:
                     System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine(); // clear buffer

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Quantity: ");
                    int quantity = sc.nextInt();

                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();

                    Product p = new Product(id, name, quantity, price);
                    manager.addProduct(p);
                    break;
                
                case 2:
                    System.out.print("Enter ID to search: ");
                    manager.searchProduct(sc.nextInt());
                    break;
                
                case 3:
                    System.out.print("Enter ID to delete: ");
                    manager.deleteProduct(sc.nextInt());
                    break;
                
                case 4:
                    System.out.print("Enter ID: ");
                    int updateId = sc.nextInt();
                    System.out.print("Enter New Quantity: ");
                    int newQty = sc.nextInt();
                    manager.updateQuantity(updateId, newQty);
                    break;
                
                case 5:
                    manager.displayAllProducts();
                    break;

                case 6:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }while(choice!=6);

        sc.close();
    }
}