import java.util.Scanner;

public class JavaCraps{
    public static void main(String[] args){
        
        Scanner input = new Scanner(System.in);
        boolean keepPlaying = true;
        System.out.println("Welcome to Street Craps!");
        
        while (keepPlaying){
            System.out.println("\n--- NEW ROUND ---");
            System.out.println("Press Enter to Roll the Come Out Roll...");
            input.nextLine();
            
            int comeOutRoll1 = (int)(Math.random() * (6) + 1);
            int comeOutRoll2 = (int)(Math.random() * (6) + 1);
            int comeOutRoll = comeOutRoll1 + comeOutRoll2;
            System.out.println("You Rolled a " + comeOutRoll);
            
            if (comeOutRoll == 7 || comeOutRoll == 11){
                System.out.println("Pass! You Win the Come Out Roll!");
            }
            else if (comeOutRoll == 2 || comeOutRoll == 3 || comeOutRoll == 12){
                System.out.println("Craps! You Lose.");
            }
            else{
                // If it's not a win or loss, it becomes the Point
                int newPoint = comeOutRoll;
                System.out.println("The Point is Now: " + newPoint);
                
                int currentRoll = 0;
                
                // TODO 4: De Morgan's Law
                // Write a while loop condition that continues rolling as long as:
                // currentRoll is NOT the point AND currentRoll is NOT 7.
                // HINT: Use De Morgan's Law format: !(a || b) instead of (!a && !b)
                boolean dcondition = true;
                while (dcondition){
                    System.out.println("Press Enter to Roll for the Point...");
                    input.nextLine();
                    
                    int dieOne = (int)(Math.random() * (6) + 1);
                    int dieTwo = (int)(Math.random() * (6) + 1);
                    currentRoll = dieOne + dieTwo;
                    
                    System.out.println("You Rolled a " + currentRoll);
                    if(currentRoll == newPoint){
                        System.out.println("You Hit the Point! You Win!");
                        dcondition = false;
                    }
                    else if {
                        System.out.println("7 Out! You Lose.");
                    }
                }
            }
            
            /*
            System.out.print("\nDo you want to play again? (yes/no): ");
            String response = input.nextLine();
            
            // TODO 5: String .equals() method
            // We cannot use == to compare Strings in Java because they are Objects.
            // Update the condition below to check if 'response' equals "yes".
            if (missingSomthinghere) {
                keepPlaying = true;
            } else {
                keepPlaying = false;
                System.out.println("Thanks for playing!");
            }
            */
        }
        input.close();
    }
}
