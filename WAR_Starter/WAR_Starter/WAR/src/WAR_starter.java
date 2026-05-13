import java.util.Random;
import java.util.Scanner;

public class WAR_starter {
    public static void main(String[] args){
        String  continueplay =  "Y";
        Scanner Input = new Scanner(System.in);
    while(continueplay.equals("Y")){
        // Generation of 2 random cards (1-52)
        Random rand = new Random();
        int computerCARD = rand.nextInt(51)+1;
        int userCARD = rand.nextInt(51)+1; 
        if(computerCARD == 0){
            computerCARD += 1;
        }
        if(userCARD == 0){
            userCARD += 1;
        }

        //YOUR CODE GOES HERE
        char suituser = 'A';
        char suitcomputer = 'B';

        if (computerCARD <= 13)
        {suitcomputer = 'C';}
        else if (computerCARD <=26)
        {suitcomputer = 'D';}
        else if (computerCARD <=39)
        {suitcomputer = 'H';}
        else 
        {suitcomputer = 'S';}


         if (userCARD <= 13)
        {suituser = 'C';}
        else if (userCARD <=26)
        {suituser = 'D';}
        else if (userCARD <=39)
        {suituser = 'H';}
        else 
        {suituser = 'S';}

        int numuser = userCARD;
        int numcomputer = computerCARD;

            if (numuser <= 13)
            {numuser = userCARD;}
            else if (numuser <=26)
            {numuser = userCARD -13;}
            else if (numuser <= 39)
            {numuser = userCARD -26;}
            else if (numuser <= 52)
            {numuser = userCARD -39;}


            if (numcomputer <= 13)
            {numcomputer = computerCARD -0;}
            else if (numcomputer <=26)
            {numcomputer = computerCARD -13;}
            else if (numcomputer <= 39)
            {numcomputer = computerCARD -26;}
            else if (numcomputer <= 52)
            {numcomputer = computerCARD -39;}


            

        String finalcardCOMPUTER =   Character.toString(suitcomputer) + String.valueOf(numcomputer);
        String finalcardUSER =    Character.toString(suituser) + String.valueOf(numuser);

        if (numcomputer > numuser)
        {System.out.println("Computer Wins!");}
        else if (numcomputer < numuser)
            {System.out.println("user Wins!");}
        else {{System.out.println("WAR!");}}
        //

        // Final send of 2 cards value (suit + value) to be outputted as ASCII cards
        printAsciiEval(finalcardCOMPUTER, finalcardUSER);
        continueplay = Input.nextLine();
    }
    Input.close();
    }
    public static void printAsciiEval(String computerCard, String userCard) {

        if(computerCard.length() == 2){
            printAscii_2Char_card(computerCard);
        }else {
            printAscii_3Char_card(computerCard);
        }

        System.out.println("------------");
        System.out.println("--COMPUTER--");
        System.out.println("------------");
        System.out.println("-----VS-----");
        System.out.println("------------");
        System.out.println("----USER----");
        System.out.println("------------");

        if(userCard.length() == 2){
            printAscii_2Char_card(userCard);
        }else {
            printAscii_3Char_card(userCard);
        }
    }

    public static void printAscii_2Char_card(String card){
        // Top of the computer card
        System.out.println("┌─────────┐");
        // Upper part of the card with the character
        System.out.println("│" + card + "       │"); // top-left corner of the card
        System.out.println("│         │");
        System.out.println("│         │");
        System.out.println("│    " + card + "   │"); // middle of the card
        System.out.println("│         │");
        System.out.println("│         │");
        // Bottom part of the card with the character mirrored
        System.out.println("│       " + card + "│"); // bottom-right corner of the card
        // Bottom of the card
        System.out.println("└─────────┘");
    }

    public static void printAscii_3Char_card(String card){
        // Top of the computer card
        System.out.println("┌──────────┐");
        // Upper part of the card with the character
        System.out.println("│" + card + "       │"); // top-left corner of the card
        System.out.println("│          │");
        System.out.println("│          │");
        System.out.println("│    " + card + "   │"); // middle of the card
        System.out.println("│          │");
        System.out.println("│          │");
        // Bottom part of the card with the character mirrored
        System.out.println("│       " + card + "│"); // bottom-right corner of the card
        // Bottom of the card
        System.out.println("└──────────┘");
    }
}
