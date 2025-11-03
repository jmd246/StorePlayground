package controller;

import io.javalin.Javalin;


//singleton pattern
public class Controller {

    static private Controller app;





    private Controller(){
        Javalin javalin = Javalin.create().start(7000);
        javalin.get("/", ctx -> ctx.result("Hello, World!")); 
        javalin.get("/products", ctx ->{
            Repo.ProductDAO productDAO = new Repo.ProductDAO();
            productDAO.getProducts();
        }); 
    }

    static public Controller getInstance(){
        if(app == null){
            app = new Controller();
        }
        return app;
    }
    

    
    
}
