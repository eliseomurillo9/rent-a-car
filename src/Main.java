import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static boolean running = true;
    static ArrayList<Car> carList = new ArrayList<>(List.of(new Car("Sedan", "Corolla", "Toyota"), new Car("Pick-up", "Silverado", "Chevrolet"), new Car("Electric", "Prius", "Toyota"), new Car("Sedan", "Corsa", "Opel"), new Car("Truck", "Tundra", "Toyota")));
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


         do {
             System.out.println("""
                Welcome to rent your car !
                
                Tell us what would you like to do today
                
                1- Show available cars
                2- Book a car
                3- See car list(even non available)
                
                Type your selection:""");

             String inputString = scanner.nextLine();

             switch (inputString) {
                 case "1":
                     for (var car : carList) {
                         if (!car.isBooked()) {
                             System.out.printf("Brand: %s | Model: %s | Type: %s%n",
                                     car.getBrand(),
                                     car.getModel(),
                                     car.getType()
                             );
                         }
                     }
                     programActions(scanner);

                     break;
                 case "2":
                     System.out.println("Enter the car name:");
                     String carInput = scanner.nextLine();
                     var selectedCar = carList.stream()
                             .filter(car -> car.getModel().equals(carInput))
                             .findAny()
                             .orElse(null);
                     if (selectedCar == null) {
                         System.out.println("Car not found!");
                         programActions(scanner);
                         // If I use return, it will exit the method, the rest won
                         break;
                     }

                     try {
                            selectedCar.reserve();
                         System.out.printf("%s has been booked successfully!", selectedCar.getDisplayName());
                     } catch (IllegalStateException e) {
                         System.out.println(e.getMessage());
                     }

                     programActions(scanner);
                     break;
                 case "3":

                     for (var carItem: carList) {
                         System.out.printf("Brand: %s | Model: %s | Type: %s | Available: %s%n",
                                 carItem.getBrand(),
                                 carItem.getModel(),
                                 carItem.getType(),
                                 carItem.isBooked() ? "Yes" : "No"
                         );
                     }
                     programActions(scanner);
                     break;
                 default:
                     System.out.println("Invalid input!");

             }

         } while (running);
        scanner.close();
    }

    public static void programActions(Scanner scanner) {
        System.out.println("""
                
                
                --- What you wanna do know? ---
                """);
        System.out.println("1- Go back");
        System.out.println("2- Close program");
        System.out.println("Make your choose");
        String input = scanner.nextLine();
        switch (input) {
            case "1":
                break;
            case "2":
                System.out.println("Goodbye!");
                running = false;
                break;
            default:
                System.out.println("Invalid input!");
        }
    }
}