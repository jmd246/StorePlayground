package com.example;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.Product;

public class DBConnection {
    static private DBConnection instance = null;
    private Connection conn;
private void loadJdbcDriver(String user, String password) throws ClassNotFoundException{
    Class.forName("com.mysql.cj.jdbc.Driver");
    try {
        conn = DriverManager.getConnection(
            "jdbc:mysql://127.0.0.1:3306/store?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC",
            user,
            password
        );
        System.out.println("Database connected successfully!");
    } catch (SQLException e) {
        System.err.println("Failed to connect to database:");
        e.printStackTrace();
        throw new RuntimeException("Database connection failed", e);
    }
}

    private DBConnection() {
    }

    static public DBConnection getInstance() {
        if (instance == null) {
            instance = new DBConnection();
        }
        return instance;
    }

    public void disconnect() throws SQLException {
        if (conn != null && !conn.isClosed()) {
            conn.close();
        }
    }
    public void executeQuery(String query, ArrayList<Product> objects ) throws SQLException {
        try{
           loadJdbcDriver("root", "");
        }
        catch(ClassNotFoundException e){
            e.printStackTrace();
        }

        //less secure way to execute queries
        PreparedStatement pstmt = conn.prepareStatement(query);
        ResultSet rs = pstmt.executeQuery();
        while(rs.next()){
            //get name and id for Model class
            String name = rs.getString("name");
            int id = rs.getInt("product_id");
            double price = rs.getDouble("price");
            int categoryId = rs.getInt("category_id");

            objects.add(new Product(name, id, price, categoryId ));
        }
        disconnect();
    }
    public <T> void executePreparedStatement(String query, ArrayList<T> objects ) throws SQLException {
         try{
           loadJdbcDriver("user", "");
        }
        catch(ClassNotFoundException e){
            e.printStackTrace();
        }
        //more secure way to execute queries
        PreparedStatement pstmt = conn.prepareStatement(query);
        //set parameters based on their types
        for (int i = 0; i < objects.size(); i++) {
            pstmt.setObject(i + 1, objects.get(i));
        }
        pstmt.executeUpdate();
        disconnect();
    }

}
