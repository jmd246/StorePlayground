package Repo;

import java.sql.SQLException;
import java.util.ArrayList;

import com.example.DBConnection;

import model.Product;

public class ProductDAO {
    static private DBConnection dbConnection;
        
    public void getProducts(){
        //logic to get products from database
        try {
            dbConnection = DBConnection.getInstance();
            // Sample query execution (not fetching actual data for simplicity)
           String query = "SELECT * FROM product_info";
           ArrayList<Product> products = new ArrayList<>();
           dbConnection.executeQuery(query, products);
           for(Product p : products){
               System.out.println(p.getName());
               //process each product
           }    
           dbConnection.disconnect();
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
    }    
}
