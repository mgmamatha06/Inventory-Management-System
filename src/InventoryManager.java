import java.util.*;
import java.io.*;
public class InventoryManager {
	
	
	//creating a dynamic list to hold out product objects
     private ArrayList<Product> productList = new ArrayList<>();
     
     
     //1. Logic to Add a Product
     public void addProduct(Product product) {
	 productList.add(product);
	 System.out.println("Product added successfully: " + product.getName());
    }

     
     //	2. Logic to View All Products
    public void viewInventory() {
	if(productList.isEmpty()) {
		System.out.println("Inventory is completely empty!");
		return;
	}
	

	System.out.println("\n-- Current Inventory Stock ---");
	for(Product p: productList) {
		p.displayProduct();
		}
    }
 
    
    
    // 3.Smart Business Logic: Process a Sale (Billing)
    public void sellProduct(int productId, int quantityToBuy) {
    	 // Guard check against zero or negative quantities
        if (quantityToBuy <= 0) {
            System.out.println("Error: Quantity to buy must be greater than zero.");
            return;
        }

    	for(Product p : productList) {
    		
    		//Check if the ID matches the product you want to buy!
    		if(p.getId() == productId) {
    			//Check if we have enough items in stock
    		if(p.getStockQuantity() >= quantityToBuy) {
    			
    			int newStock = p.getStockQuantity() - quantityToBuy;
    			p.setStockQuantity(newStock);
    			double totalBill = p.getPrice() * quantityToBuy;
    			System.out.println("Sale Successful total bill: " + totalBill);
    		}
    		else {
    			System.out.println("Error: Not enough stock available");
    		}
    			return;//Exit method after finding the product
    		}
    	}
    
//    This will only print if the loop finishes without finding the ID
    System.out.println("Error: Product ID not found");
    }
    
    //New Method to save data into a Text File
    public void saveToFile() {
    	try {
    		FileWriter writer = new FileWriter("inventory.txt");
    		for(Product p : productList) {
    		//Writes fields separated by commas
    			writer.write(p.getId() + "," + p.getName() +"," + p.getPrice() + "," + p.getStockQuantity() + "\n");
    			
    		}
    		writer.close();
    		System.out.println("Inventory saved permanently to file");
    		
    	}
    	catch(IOException e) {
    		System.out.println("Error saving data to file: "+ e.getMessage());
    	}
    }
    
    // 5. Load saved data from Text File on startup
    public void loadFromFile() {
        File file = new File("inventory.txt");
        
        // If no file exists yet (first time running), just skip loading
        if (!file.exists()) {
            return;
        }

        try {
            Scanner fileScanner = new Scanner(file);
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] parts = line.split(","); // Split line by commas
                
                // Extract the 4 pieces of data and recreate the Product object
                int id = Integer.parseInt(parts[0]);
                String name = parts[1];
                double price = Double.parseDouble(parts[2]);
                int stock = Integer.parseInt(parts[3]);
                
                Product p = new Product(id, name, price, stock);
                productList.add(p);
            }
            fileScanner.close();
            System.out.println("Previous inventory loaded successfully!");
        } catch (Exception e) {
            System.out.println("Error loading data from file: " + e.getMessage());
        }
    }

}
   
 
