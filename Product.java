 class Product {
private long Productid;
private String ProductName;
private double price;

public long getProductID(){
    return Productid;
}public void setProductID(long Productid){
    this.Productid=Productid;
}
public String getProductname(){
    return ProductName;
}public void setProductname(String ProductName){
    this.ProductName=ProductName;
}
public double getPRICE(){
    return price;
}public void setPRICE(double price){
    this.price=price;
}
public void  applyDiscount(double percentage){
price = price -(percentage/100*price);
}
public static void main(String[] args) {
    Product p1 = new Product();
p1.setProductID(101);
p1.setProductname("GULABGEL");
p1.setPRICE(799.90);
p1.applyDiscount(5);
System.out.println(p1.getProductname()+"DISCOUNTED PRICE: $"+p1.getPRICE());


}
}
