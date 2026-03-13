import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int bet;
        int balance = 1000000;
        int payout;
        String[] row;
        String playAgain;
        System.out.println("***************************************");
        System.out.println("Welcome to java Slots");
        System.out.println("Symbols: 🔔 🍒 🍋 🍉 ⭐ ");
        System.out.println("Your balance: $ " + balance);
        System.out.println("***************************************");

        while (balance > 0) {
            System.out.print("Place your bet: $");
            bet = scanner.nextInt();
            scanner.nextLine();
            if (bet == 0) {
                System.out.print("Please enter a positive number: ");
                bet = scanner.nextInt();
            }

            if (bet > balance) {
                System.out.println("Insufficient funds");
            } else if (bet < 0) {
                System.out.println("Please enter a positive no. for the bet");
            } else {
                balance -= bet;
                System.out.println("Spinning...");
                System.out.print("You've placed a bet of: $" + bet);
                System.out.println();

                row = spinRow();
                printRow(row);
                payout = getPayout(row, bet);


                if (payout > 0) {
                    System.out.println("You won $:" + payout);
                    balance += payout;
                    System.out.println("Your balance is now: $" + balance);
                } else {
                    System.out.println("Sorry you lost this round");
                    System.out.println();
                    System.out.println("Your balance is now: $" + balance);
                }


            }

            System.out.println("Do you want to play again(Y/N): ");
            playAgain = scanner.nextLine().toUpperCase();
            if (!playAgain.equals("Y")) {
                break;
            }
        }

        System.out.print("Game over!Your final balance is: $"+balance);


        scanner.close();
    }

    static String[] spinRow() {
        String[] symbols = {"🔔", "🍒", "🍋", "🍉", "⭐"};
        String[] row = new String[3];
        Random random = new Random();

        for (int i = 0; i < 3; i++) {
            row[i] = symbols[random.nextInt(symbols.length)];
        }
        return row;

    }

    static void printRow(String[] row) {
        System.out.println("*****************");
        System.out.println(" " + String.join("|", row));
        System.out.println("*****************");
    }

    static int getPayout(String[] row, int bet) {
        if (row[0].equals(row[1]) && row[1].equals(row[2])) {
            return switch (row[0]) {
                case "🍒" -> bet * 5;
                case "🍉" -> bet * 6;
                case "🍋" -> bet * 7;
                case "🔔" -> bet * 20;
                case "⭐" -> bet * 30;
                default -> 0;
            };
        } else if (row[0].equals(row[1])) {
            return switch (row[0]) {
                case "🍒" -> bet * 2;
                case "🍉" -> bet * 3;
                case "🍋" -> bet * 4;
                case "🔔" -> bet * 5;
                case "⭐" -> bet * 10;
                default -> 0;
            };
        } else if (row[1].equals(row[2])) {
            return switch (row[1]) {
                case "🍒" -> bet * 2;
                case "🍉" -> bet * 3;
                case "🍋" -> bet * 5;
                case "🔔" -> bet * 7;
                case "⭐" -> bet * 15;
                default -> 0;
            };
        }
        return 0;
    }

    ;
}