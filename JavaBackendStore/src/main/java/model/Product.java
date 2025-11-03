package model;

public class Product extends Model {
    
    private double price;
    private int categoryId;
    
    //private String description;
    //private String imageUrl;

    public Product(String name, int id, double price, int categoryId/*, String description, String imageUrl*/   ) {
        super(name, id);
        this.price = price;
        this.categoryId = categoryId;
        //this.description = description;
        //this.imageUrl = imageUrl;
    }
    public double getPrice() {
        return price;
    }
    public int getCategoryId() {
        return categoryId;
    }
    
    /*
    public String getDescription() {
        return description;
    }

    public String getImageUrl() {
        return imageUrl;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
    */    
}
