package dsaproject;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean playAgain = true;

        System.out.println("🎮 Welcome to Connect Four!");

        while (playAgain) {
            String level = "";
            boolean levelChosen = false;

            while (!levelChosen) {
                System.out.println("\nChoose an option:");
                System.out.println("1. EASY");
                System.out.println("2. MEDIUM");
                System.out.println("3. HARD");
                System.out.println("4. HOW TO PLAY");

                System.out.print("Enter choice (1-4): ");
                String input = sc.nextLine().trim();

                switch (input) {
                    case "1": level = "EASY"; levelChosen = true; break;
                    case "2": level = "MEDIUM"; levelChosen = true; break;
                    case "3": level = "HARD"; levelChosen = true; break;
                    case "4":
                        Tutorial.showInstructions();
                        break;
                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            }

            AIManager ai = new AIManager(level);
            Board board = new Board();

            while (true) {
                board.printBoard();

                int move = -1;
                boolean validInput = false;

                while (!validInput) {
                    System.out.print("Enter your move (0-6): ");
                    if (sc.hasNextInt()) {
                        move = sc.nextInt();
                        if (move >= 0 && move <= 6) {
                            validInput = true;
                        } else {
                            System.out.println("Not valid. Enter numbers from 0 to 6.");
                        }
                    } else {
                        System.out.println("Invalid input. Please enter a number from 0 to 6.");
                        sc.next(); // discard invalid token
                    }
                }

                if (!board.dropDisc(move, 'X')) {
                    System.out.println("Column full. Try a different column.");
                    continue;
                }

                if (board.isWin('X')) {
                    board.printBoard();
                    System.out.println("🎉 You win!");
                    break;
                }

                if (board.isFull()) {
                    board.printBoard();
                    System.out.println("🤝 Draw!");
                    break;
                }

                int aiMove = ai.getMove(board);
                System.out.println("AI chooses column: " + aiMove);
                board.dropDisc(aiMove, 'O');

                if (board.isWin('O')) {
                    board.printBoard();
                    System.out.println("💀 AI wins!");
                    break;
                }

                if (board.isFull()) {
                    board.printBoard();
                    System.out.println("🤝 Draw!");
                    break;
                }
            }

            System.out.print("\nPlay again? (Y/N): ");
            String response = sc.next().trim().toUpperCase();
            playAgain = response.equals("Y");
            sc.nextLine(); // clear buffer
        }

        System.out.println("\n👋 Thanks for playing!");
        sc.close();
    }
}



