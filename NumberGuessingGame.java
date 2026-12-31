
import java.util.Random;  
import java.util.Scanner; 

public class NumberGuessingGame {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        // Step 1: 1 se 100 ke beech ek random number generate karna
        int secretNumber = random.nextInt(100) + 1; 
        int maxAttempts = 5;  
        int attempts = 0;    
        boolean hasWon = false;

        System.out.println("=== Number Guessing Game ===");
        System.out.println("Maine 1 se 100 ke beech ek number socha hai.");
        System.out.println("Aapke paas use guess karne ke liye " + maxAttempts + " mauke hain.\n");

        // Step 2: Jab tak 5 mauke poore nahi hote, loop chalega
        while (attempts < maxAttempts) {
            System.out.print("Attempt " + (attempts + 1) + "/" + maxAttempts + " - Apna guess daalein: ");

            // Step 3: Agar user ne number ke bajay text daal diya to use sambhalna
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input! Kripya sirf ek number daalein.\n");
                scanner.next(); 
                continue;       
            }

            int userGuess = scanner.nextInt(); 
            attempts++;                       

            // Step 4: User ke number ko secretNumber se milana
            if (userGuess == secretNumber) {
                hasWon = true;
                break;
            } else if (userGuess > secretNumber) {
                System.out.println("Too high! (Number chhota hai)\n");
            } else {
                System.out.println("Too low! (Number bada hai)\n");
            }
        }

        // Step 5: Aakhiri result dikhana
        if (hasWon) {
            System.out.println("Badhai ho! Aapne " + attempts + " attempts mein sahi number (" + secretNumber + ") guess kar liya!");
        } else {
            System.out.println("Game Over! Aapke saare mauke khatam ho gaye. Sahi number tha: " + secretNumber);
        }

        scanner.close();
    }
}
