package Task1;
//Abstraction: We hide User's internal logic by using an abstract class
abstract class User {
 protected String name;
 protected String email;

 public User(String name, String email) {
     this.name = name;
     this.email = email;
 }

 // Polymorphism: Abstract method to be overridden
 public abstract void displayInfo();
}

//Inheritance: Customer inherits from User
class Customer extends User {
 private String address;

 public Customer(String name, String email, String address) {
     super(name, email);
     this.address = address;
 }

 // Polymorphism: displayInfo behaves differently for Customer
 @Override
 public void displayInfo() {
     System.out.println("Customer: " + name + ", Email: " + email + ", Address: " + address);
 }
}

//Inheritance: Restaurant inherits from User
class Restaurant extends User {
 private String location;

 public Restaurant(String name, String email, String location) {
     super(name, email);
     this.location = location;
 }

 @Override
 public void displayInfo() {
     System.out.println("Restaurant: " + name + ", Email: " + email + ", Location: " + location);
 }
}

//Encapsulation: FoodItem keeps fields private and exposes getters/setters
class FoodItem {
 private String itemName;
 private double price;

 public FoodItem(String itemName, double price) {
     this.itemName = itemName;
     this.price = price;
 }

 public String getItemName() {
     return itemName;
 }

 public double getPrice() {
     return price;
 }
}

//Order class (uses composition)
class Order {
 private Customer customer;
 private FoodItem item;

 public Order(Customer customer, FoodItem item) {
     this.customer = customer;
     this.item = item;
 }

 public void placeOrder() {
     System.out.println("\nOrder placed successfully!");
     customer.displayInfo();
     System.out.println("Ordered: " + item.getItemName() + " | Price: $" + item.getPrice());
 }
}

//Main class to test everything
public class FoodDeliveryApp {
 public static void main(String[] args) {
     Customer customer = new Customer("Alice", "alice@gmail.com", "123 Park Street");
     Restaurant restaurant = new Restaurant("Pizza Hub", "contact@pizzahub.com", "Downtown");

     FoodItem pizza = new FoodItem("Pepperoni Pizza", 12.99);

     Order order = new Order(customer, pizza);

     customer.displayInfo();
     restaurant.displayInfo();
     order.placeOrder();
 }
}


