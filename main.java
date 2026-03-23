import java.util.*;

public class main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        App.auto_register();
        System.out.println("Welcome to the Food Delivery App");
        System.out.println("1. Customer\n2. Restaurant\n3. Delivery Boy\n4. Exit");
        int option = s.nextInt();
        s.nextLine();
        while(true){
        switch(option) {
            case 1:
                System.out.println("1. Register Customer\n2. Order Food\n3. Rate\n 4. exit");
                int choice = s.nextInt();
                s.nextLine();
                if(choice == 1) {
                    System.out.print("Enter the name of the customer");
                    String name = s.nextLine();
                    System.out.print("Enter the moblie number of the customer");
                    String number = s.nextLine();
                    App.register_customer(name,number);
                }

                else if(choice == 2) {
                    System.out.println("Available Restaurants:");
                    App.display_Restraunts();

                    System.out.println("Enter restaurant name:");
                    String resName = s.nextLine();

                    Restaurant.displayMenu();

                    System.out.println("Enter food item:");
                    String food = s.nextLine();

                    Restaurant.placeOrder(food, resName);
                }

                else if(choice == 3) {
                    System.out.println("Rate Restaurant or Delivery Agent?");
                    String type = s.nextLine();

                    if(type.equalsIgnoreCase("restaurant")) {
                        System.out.println("Enter restaurant name:");
                        String name = s.nextLine();
                        System.out.println("Enter rating (1-5):");
                        int r = s.nextInt();
                        Rating.rateRestaurant(name, r);
                    } else {
                        System.out.println("Enter delivery agent name:");
                        String name = s.nextLine();
                        System.out.println("Enter rating (1-5):");
                        int r = s.nextInt();
                        Rating.rateDelivery(name, r);
                    }
                }else if(choice == 4) {
                    System.out.println("Exiting...");
                    break;
                }
                break;

            case 2:
                 System.out.println("Enter restaurant name:");
                 String name = s.nextLine();
                 System.out.println("Enter location:");
                 String loc = s.nextLine();
                App.registerRestraunt(name, loc);
                break;

            case 3:
                System.out.println("Enter delivery boy name:");
                String deliveryboyname = s.nextLine();
                System.out.println("Enter location:");
                String deliveryboyloc = s.nextLine();
                App.register_deliveryboy(deliveryboyname,deliveryboyloc);
                break;
            case 4:
                    System.out.println("Exiting...");
                    return;
        }
        s.close();
    }
    }
}

class App {
    static Map<String,String> restraunt = new HashMap<>();
    static Map<String,String> deliveryboy = new HashMap<>();
    static Map<String,String> customer = new HashMap<>();

    static void auto_register() {
        deliveryboy.put("ramesh","A");
        deliveryboy.put("suresh","B");
        deliveryboy.put("rakesh","C");

        restraunt.put("kumaraguru","A");
        restraunt.put("sam","B");
        restraunt.put("rudhra","C");
    }

    static void registerRestraunt(String name , String loc) {
        restraunt.put(name, loc);
    }

    static void display_Restraunts() {
        for(Map.Entry<String,String> e : restraunt.entrySet()) {
            System.out.println(e.getKey() + " -> Location: " + e.getValue()+" -> Rating: "+Rating.restaurantRatings.get(e.getKey()));
        }
    }

    static void register_deliveryboy(String name , String loc) {
        deliveryboy.put(name, loc);
    }

    static void register_customer(String name , String number) {
        customer.put(name,number);
    }
}

class Restaurant extends App {
    static Map<String,Integer> menu = new HashMap<>();

    static void displayMenu() {
        menu.put("dosa",20);
        menu.put("idli",15);
        menu.put("dal rice",50);

        System.out.println("Menu:");
        for(Map.Entry<String,Integer> e : menu.entrySet()) {
            System.out.println(e.getKey() + " -> ₹" + e.getValue());
        }
    }

    static void placeOrder(String food, String resName) {
        if(!menu.containsKey(food)) {
            System.out.println("Food not available");
            return;
        }

        System.out.println("Order placed at " + resName+"which has a rating of"+Rating.restaurantRatings.get(resName));

        DeliveryAgent.assignAgent(resName);
    }
}

class DeliveryAgent extends App {
    static void assignAgent(String location) {
        for(Map.Entry<String,String> e : deliveryboy.entrySet()) {
            if(e.getValue().equals(Restaurant.restraunt.get(location))) {
                System.out.println("Delivery assigned to: " + e.getKey() + " from location: " + e.getValue() + "with the rating of"+ Rating.deliveryRatings.get(e.getKey()));
                return;
            }
        }
        System.out.println("No delivery agent available");
    }
}

class Rating {
    static Map<String,Integer> restaurantRatings = new HashMap<>();
    static Map<String,Integer> deliveryRatings = new HashMap<>();

    static void rateRestaurant(String name, int rating) {
        restaurantRatings.put(name, rating);
        System.out.println("Restaurant rated successfully");
    }

    static void rateDelivery(String name, int rating) {
        deliveryRatings.put(name, rating);
        System.out.println("Delivery agent rated successfully");
    }
}