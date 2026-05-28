import java.util.*;
class Product
{
    String productId,productName;
    int quantity;
    double price;
    Product(String productId,String productName,int quantity,double price)
    {
        this.productId=productId;
        this.productName=productName;
        this.quantity=quantity;
        this.price=price;
    }
    public void setquantity(int quantity)
    {
        this.quantity=quantity;
    }
    public void setprice(double price)
    {
        this.price=price;
    }
    public String getproductId(){
        return productId;
    }
    public String getproductName(){
        return productName;
    }
    public double getPrice(){
        return price;
    }
    public int getquantity()
    {
        return quantity;
    }
    @Override
    public String toString() {
        return "ID: " + productId + " | Name: " + productName + " | Qty: " + quantity + " | Price: $" + price;
    }
}
class Code
{
     HashMap<String,Product> hm=new HashMap<>();
    public void addProduct( Product product)
    {
        if(hm.containsKey(product.productId))
        {
            System.out.println("Product exists..!");
            return;
        }
        hm.put(product.getproductId(),product);
        System.out.println("Product added..");
    
     
    }
    public void updateProduct(String productId,int newQuant , double newPrice)
    {
        if(hm.containsKey(productId))
        {
            Product prod=hm.get(productId);
            prod.setquantity(newQuant);
            prod.setprice(newPrice);
            System.out.println("Updated: " + productId);

        }
        else{
            System.out.println("Product not found..");
        }
    }
    public void deleteProduct(String productId)
    {
       if(hm.remove(productId)!=null)
       {
        System.out.println("Deleted: "+productId );
       }
       else{
         System.out.println("Product not found.");
       }
    }
    public void display()
    {
        for(Product p:hm.values()){
            System.out.println(p);
        }
    }


}
class Main
{
    public static void main(String [] args)
    {
        Code c=new Code();
        Product p1=new Product("p101","Laptop",10,58900);
        Product p2=new Product("p102","Keyboard", 8, 30100);
        Product p3=new Product("p103","Mouse",5,1200);
        c.addProduct(p1);
        c.addProduct(p2);
        c.addProduct(p3);
        c.display();
        c.updateProduct("p103",7,1500);
        c.display();
        c.deleteProduct("p102");
    }
}