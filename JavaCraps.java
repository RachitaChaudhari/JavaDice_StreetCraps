import java.util.Scanner;

public class JavaCraps{
    public static void main(String[] args){
        
        Scanner input = new Scanner(System.in);
        boolean keepPlaying = true; // Keeps the Loop Running if Necessary
        System.out.println("Welcome to Street Craps!");
        
        while (keepPlaying){
            System.out.println("\n--- NEW ROUND ---");
            System.out.println("Press Enter to Roll the Come Out Roll...");
            input.nextLine();
            
            int comeOutRoll1 = (int)(Math.random() * (6) + 1); // Rolls Dice #1
            int comeOutRoll2 = (int)(Math.random() * (6) + 1); // Rolls Dice #2
            int comeOutRoll = comeOutRoll1 + comeOutRoll2; // Final Dice Roll
            System.out.println("You Rolled a " + comeOutRoll);
            
            if (comeOutRoll == 7 || comeOutRoll == 11){ // Pass Criteria
                System.out.println("Pass! You Win the Come Out Roll!");
            }
            else if (comeOutRoll == 2 || comeOutRoll == 3 || comeOutRoll == 12){ // Craps Criteria
                System.out.println("Craps! You Lose.");
            }
            else{ // If Neither of the Criteria are Met (Point System)
                int newPoint = comeOutRoll; // newPoint can be [1, 4, 5, 6, 8, 9, 10]
                System.out.println("The Point is Now: " + newPoint);
                int currentRoll = 0;
                
                boolean dcondition = true; // Keeps the Loop Running if Necessary
                while (dcondition){
                    System.out.println("Press Enter to Roll for the Point...");
                    input.nextLine();
                    
                    int dieOne = (int)(Math.random() * (6) + 1); // Rolls Dice #1
                    int dieTwo = (int)(Math.random() * (6) + 1); // Rolls Dice #2
                    currentRoll = dieOne + dieTwo; // Final Dice Roll
                    
                    System.out.println("You Rolled a " + currentRoll);
                    if (!((currentRoll == newPoint) || (currentRoll == 7))){ // De Morgan's Law
                        continue;
                    }
                    else{
                        if (currentRoll == 7){ // User Loses
                            System.out.println("7 Out! You Lose.");
                        }
                        if (currentRoll == newPoint){ // User Wins
                            System.out.println("You Hit the Point! You Win!");
                        }

                        dcondition = false; // Stops the Loop from Running
                    }
                }
            }
            
            boolean nextRoundQuestion = true; // If the User Does not Answer with "Yes" or "No"
            while (nextRoundQuestion){
                System.out.print("\nDo you Want to Play Again? (Yes/No): ");
                String userResponse = input.nextLine();

                if (userResponse.equals("Yes") || userResponse.equals("yes")){ // Uses .equals() for Java
                    keepPlaying = true;
                    nextRoundQuestion = false; // Stops the Question from Being Asked
                }
                else if (userResponse.equals("No") || userResponse.equals("no")){
                    keepPlaying = false; // Stops the Loop from Running
                    System.out.println("Thanks for Playing!");
                    nextRoundQuestion = false; // Stops the Question from Being Asked
                }
            }
        }
        input.close();
    }
}
