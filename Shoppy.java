// shopping cart program

import java.util.Scanner;

class Shop{
    private String name;
    private int quantity;
    private double price;

    protected void setName(String name) {
        this.name = name;
    }
    protected void setQuantity(int quantity){
        this.quantity=quantity;
    }
    protected void setPrice(double price){
        this.price=price;
    }
    public String getName(){
        return this.name;
    }
    public int getQuantity(){
        return this.quantity;
    }
    public double getPrice(){
        return this.price;
    }
    public double getTotalPrice(){
        return this.price * this.quantity;
    }
}

class Cart extends Shop{
    public void itemName(String name){
        super.setName(name);
    }
    public void itemQuantity(int quantity){
        super.setQuantity(quantity);
    }
    public void itemPrice(double price){
        super.setPrice(price);
    }

}
class Counter extends Cart{
    public void count(int ii){
        Scanner sc=new Scanner(System.in);
        double sum=0;
        for(int i=1;i<=ii;i++){
            System.out.print("\nEnter the item name: ");
            itemName(sc.nextLine());
            System.out.print("\nEnter the quantity: ");
            itemQuantity(sc.nextInt());
            sc.nextLine();
            System.out.print("\nEnter the Price: ");
            itemPrice(sc.nextDouble());
            sc.nextLine();

            System.out.printf("\nItem No. %d,Item Name: %s, Item Quantity: %d , Item Price: %.2f\n",i,getName(),getQuantity(),getTotalPrice());
            sum+=getTotalPrice();
        }
        System.out.println("Total Items: "+ii+", Total price: "+sum);
        System.out.println("Your program has been successfully executed.");
    }
}
class Shoppy {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        Counter c=new Counter();
        System.out.print("How many items you wanna add: ");
        int ii=sc.nextInt();
        c.count(ii);
    }
}