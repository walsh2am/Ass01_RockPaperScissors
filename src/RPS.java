import java.util.Scanner;

public class RPS {
    static void main(String[] args) {
        String playA;
        String playB;
        String done = "";
        String trash = "";
        String result = "";
        boolean doneYN = false;
        boolean gotMoveA, gotMoveB;
        gotMoveA = gotMoveB = false;
        boolean gotEnd = false;

        Scanner in =  new Scanner(System.in);


        do {
            do {
                System.out.print("Player A enter move [RPS]: ");
                playA = in.nextLine();
                playA = playA.toUpperCase();

                if (playA.equals("R") || playA.equals("P") || playA.equals("S")) {
                    System.out.println("Player A move: " + playA);
                    gotMoveA = true;
                } else {
                    trash = playA;
                    System.out.println("That is not a valid move (" + trash + "); please input a valid move.");
                    //in.nextLine();
                }
            } while (!gotMoveA);

            do {
                System.out.print("Player B enter move [RPS]: ");
                playB = in.nextLine();
                playB = playB.toUpperCase();

                if (playB.equals("R") || playB.equals("P") || playB.equals("S")) {
                    System.out.println("Player B move: " + playB);
                    gotMoveB = true;
                } else {
                    trash = playB;
                    System.out.println("That is not a valid move (" + trash + "); please input a valid move.");
                    //in.nextLine();
                }
            } while (!gotMoveB);

            if (playA.equals("R")) {
                if (playB.equals("R")) {
                    System.out.println("Rock vs. Rock; it's a tie!");
                    result = ("A tie!");
                } else if (playB.equals("P")) {
                    System.out.println("Paper covers rock; Player B wins!");
                    result = ("Player B wins!");
                } else {
                    System.out.println("Rock crushes scissors; Player A wins!");
                    result = ("Player A wins!");
                }
            } else if (playA.equals("P")) {
                if (playB.equals("R")) {
                    System.out.println("Paper covers rock; Player A wins!");
                    result = ("Player A wins!");
                } else if (playB.equals("P")) {
                    System.out.println("Paper vs. paper; it's a tie!");
                    result = ("A tie!");
                } else {
                    System.out.println("Scissor cuts paper; Player B wins!");
                    result = ("Player B wins!");
                }
            } else if (playA.equals("S")) {
                if (playB.equals("R")) {
                    System.out.println("Rock crushes scissors; Player B wins!");
                    result = ("Player B wins!");
                } else if (playB.equals("P")) {
                    System.out.println("Scissor cuts paper; Player A wins!");
                    result = ("Player A wins!");
                } else {
                    System.out.println("Scissor vs. scissor; it's a tie!");
                    result = ("A tie!");
                }
            }

            do {
                System.out.print("Do you want to play again? (Y/N)? ");
                done = in.nextLine();
                done = done.toUpperCase();
                if (done.equals("Y")) {
                    System.out.println("You chose (" + done + "); so you'll play again");
                    gotEnd = true;
                    gotMoveA = gotMoveB = false;
                    result = "";
                    in.nextLine();
                } else if (done.equals("N")) {
                    System.out.println("You chose (" + done + "); game is over! Result: " + result);
                    gotEnd = true;
                    doneYN = true;
                } else {
                    trash = done;
                    System.out.println("You inputted (" + trash + "); that doesn't answer my question; please try again.");
                }
            }while (!gotEnd);
        } while (!doneYN);


    }
}
