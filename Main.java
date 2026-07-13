import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double billAmount = 0.0;
        boolean isValid = false;

        while (!isValid) {
            System.out.print("Enter Bill Amount (in Pesos): ");
            
            if (scanner.hasNextDouble()) {
                billAmount = scanner.nextDouble();
                
                if (billAmount > 0) {
                    isValid = true;
                } else {
                    System.out.println("Error: Bill amount must be greater than zero. Please try again.\n");
                }
            } else {
                System.out.println("Error: Invalid input. Please enter a valid number.\n");
                scanner.next(); // Clears the invalid input out of the scanner buffer
            }
        }

        double tipPercentage = 0.0;
        if (billAmount <= 500) {
            tipPercentage = 0.05; 
        } else if (billAmount <= 1000) 
            tipPercentage = 0.10; 
        } else {
            tipPercentage = 0.15;
        }
        
        double tipAmount = billAmount * tipPercentage;

        System.out.println("\n--- Bill Summary ---");
        System.out.printf("Total Bill Amount: Php %.2f\n", billAmount);
        System.out.printf("Tip Amount (%d%%): Php %.2f\n", (int)(tipPercentage * 100), tipAmount);

        scanner.close();
    }
}
