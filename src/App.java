import java.lang.runtime.SwitchBootstraps;
import java.util.Scanner;

public class App {
    enum Direction{
        NORTH, SOUTH, EAST, WEST, QUIT
    }
    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);
        Direction direction;

        // Introduction to the game
        System.out.println("Welcome to the Ultimate Adventure Game!");
        System.out.println("You find yourself in a dark forest. Choose a direction to explore.");

        while (true) {
            System.out.println();
            System.out.print("Enter a direction (NORTH, SOUTH, EAST, WEST) or type QUIT to exit: ");
            String input = scanner.nextLine().trim().toUpperCase();

            if (!input.equals("NORTH") && !input.equals("SOUTH") && 
                !input.equals("EAST") && !input.equals("WEST") && 
                !input.equals("QUIT")) {
                System.out.println("Invalid direction. Try again.");
                continue;
            }

            direction = Direction.valueOf(input);
            switch (direction) {
                case NORTH:
                    System.out.println("You head north and find a peaceful river.");
                    break;
                case SOUTH:
                    System.out.println("You head south and encounter a dense jungle.");
                    break;
                case EAST:
                    System.out.println("You head east and discover an ancient temple.");
                    break;
                case WEST:
                    System.out.println("You head west and find a small village.");
                    break;
                case QUIT:
                    System.out.println("Thank you for playing! Your adventure ends here.");
                    break;
            }
        }

      
        }

    }
