package dsaproject;

public class Tutorial {
    public static void showInstructions() {
        System.out.println("\n📘 HOW TO PLAY CONNECT FOUR:");
        System.out.println("- The game is played on a 6-row by 7-column grid.");
        System.out.println("- You are 'X'. The AI is 'O'.");
        System.out.println("- Players take turns dropping discs into columns numbered 0 to 6.");
        System.out.println("- Discs fall to the lowest available space in the chosen column.");
        System.out.println("- The goal is to connect four of your discs in a row:");
        System.out.println("  → Horizontally, vertically, or diagonally.");
        System.out.println("- First to connect four wins. If the board fills up, it's a draw.\n");

        System.out.println("🧩 Sample Board:");
        System.out.println("| | | | | | | |");
        System.out.println("| | | | | | | |");
        System.out.println("| | | | | | | |");
        System.out.println("| | | | | | | |");
        System.out.println("| | | | | | | |");
        System.out.println("|X|O|X|O| | | |");
        System.out.println(" 0 1 2 3 4 5 6\n");

        System.out.println("🎯 Example:");
        System.out.println("- If you enter column 4, your disc 'X' will drop into the bottom row at column 4.");
        System.out.println("- Try to block the AI and build your own line of 4!");
        System.out.println("- Ready to play? Choose a difficulty level and start the game.\n");
    }
}

