import java.util.*;
public class InventoryManager {
    private HashMap<Integer, Product> products=new HashMap<>();

    // To Add a product to inventory
    public void addProduct(Product product){
        products.put(product.getId(), product);
        System.out.println("Product added: " + product.getName());
    }

    // To Search for a product by ID
    public void searchProduct(int id){
        Product p=products.get(id);
        if(p!=null){
            p.display();
        }else{
            System.out.println("Product not found with ID: " + id);
        }
    }

    // To Delete a product by ID
    public void deleteProduct(int id){
        if(products.containsKey(id)){
            products.remove(id);
            System.out.println("Product with ID " + id + " deleted.");
        }else{
            System.out.println("Product not found with ID: " + id);
        }
    }

    // To Update the quantity of a product
    public void updateQuantity(int id, int newQuantity){
        Product p=products.get(id);
        if(p!=null){
            p.setQuantity(newQuantity);
            System.out.println("Quantity updated for product ID " + id);
        }else{
            System.out.println("Product not found with ID: " + id);
        }
    }

    // To Display all products in inventory

    public void displayAllProducts(){
        if(products.isEmpty()){
            System.out.println("No products in inventory.");
        }else{
            for(Product p: products.values()){
                p.display();
                System.out.println("-------------------");
            }
        }
    }


}