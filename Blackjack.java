import java.util.ArrayList;
import java.util.Scanner;

public class Blackjack {
    //add a new suit of cards to the given deck
    public static void addSuit(String suit, ArrayList<Card> deck){
        //13 cards in each suit
        for(int i = 1; i <= 13; i++){
            //switch case for each card
            switch (i) {
                //Ace
                case 1 -> deck.add(new Card(11, suit, "Ace"));
                //number cards
                case 2, 3, 4, 5, 6, 7, 8, 9, 10 -> deck.add(new Card(i, suit, i+""));
                //face cards
                case 11 -> deck.add(new Card(10, suit, "Jack"));
                case 12 -> deck.add(new Card(10, suit, "Queen"));
                case 13 -> deck.add(new Card(10, suit, "King"));
                default -> throw new AssertionError();
            }
        }
    }

    //create a full normal deck
    public static ArrayList<Card> newDeck(){
        ArrayList<Card> deck = new ArrayList<>();
        //add each suit of cards to the deck
        addSuit("Hearts", deck);
        addSuit("Spades", deck);
        addSuit("Diamonds", deck);
        addSuit("Clubs", deck);
        return deck;
    }

    //code for player choice making process
    public static void choices(ArrayList<Card> deck, Player user, Scanner scnr){
        while(user.getValue() < 21){
            System.out.println("Do you want to hit or stand? (Respond with 'stand' or 'hit') ");
            String response;
            while (true) { 
                try {
                    response = scnr.next();
                    if(response.equals("stand") || response.equals("hit")) break;
                    System.out.println("Please enter a valid response (stand or hit).");
                } catch (Exception e) {
                    System.out.println("Please enter a valid response (stand or hit).");
                    response = scnr.next();
                }
            }
            if(response.equals("hit")){
                user.draw(deck);
                System.out.print("You have ");
                user.printHand();
                System.out.println(".");
                if(user.getValue() > 21 && user.hasAce()){
                    user.getAce().aceAsOne();
                }
            }
            else{
                return;
            }
        }
    }

    public static void main(String[] args) {
        //boolean, eventually this will all be a do-while
        boolean playing = true;
        //scanner for user input
        Scanner scnr = new Scanner(System.in);
        //create Player object for the dealer
        Dealer steve = new Dealer("Dealer");
        //create Player object for the user
        Player user = new Player("User");
        do{
            //check for valid balance
            if(user.getChips() <= 0){
                System.out.println("You are out of funds! Come again later!");
                break;
            }

            //ask if the user wishes to play
            System.out.println("You have $" + user.getChips() + " . Would you like to play? (y / n)");
            String play;
            while (true) { 
                try {
                    play = scnr.next();
                    if(play.equals("y") || play.equals("n")) break;
                    System.out.println("Please enter a valid response (y / n).");
                } catch (Exception e) {
                    System.out.println("Please enter a valid response (stand or hit).");
                    play = scnr.next();
                }
            }
            //if not, break
            if(play.equals("n")){
                break;
            }
            //create a new deck;
            ArrayList<Card> deck = newDeck();

            //assign starting hand to dealer
            steve.startHand(deck);

            //assign starting hand to user
            user.startHand(deck);

            //prompt the user for bet amount until they enter a valid number, accounting for out of bounds numbers and non-numbers
            double bet;
            System.out.println("You have $" + user.getChips() + ". How much would you like to bet ($2 - $500)?");
            while (true) { 
                try {
                    bet = scnr.nextDouble();
                    if(bet >= 2 && bet <= 500) break;
                    System.out.println("Please enter a valid number.");
                } catch (Exception e) {
                    System.out.println("Please enter a valid number.");
                    scnr.next();
                }
            }

            //dealer shows only one card
            Card shown = steve.flop();
            System.out.println("The dealer shows " + shown.getFace() + " of " + shown.getSuit() + ".");

            //print the cards the user has
            System.out.print("You have ");
            user.printHand();
            System.out.println(".");

            //check for the dealer having a natural blackjack
            if(shown.getValue() == 11 || shown.getValue() == 10){
                System.out.println("The dealer is checking for a natural 21.");
                if(steve.hasNatural()){
                    //user also has natural
                    if(user.getValue() == 21){
                        System.out.println("You both have natural blackjacks! Gain back your bet of $" + bet + "!");
                        continue;
                    }
                    else{
                        System.out.println("Dealer has a blackjack! Lose your bet of $" + bet + "!");
                        user.addChips(-bet);
                        continue;
                    }
                }
                else{
                    System.out.println("Dealer does not have a blackjack.");
                }
            }

            //only user natural blackjack
            if(user.getValue() == 21){
                System.out.print("You have a natural blackjack! You win 1.5 times your bet: $" + (bet * 1.5) + "!");
                user.addChips(bet * 1.5);
                continue;
            }

            choices(deck, user, scnr);
            if(user.getValue() > 21){
                System.out.println("You busted! Lose $" + bet);
                user.addChips(-bet);
                continue;
            }
            
            if(user.getValue() != 21){
                System.out.print("You have ");
                user.printHand();
                System.out.println(".");
            }

            steve.descisions(deck);
            System.out.print("The dealer has ");
            steve.printHand();
            System.out.println(".");
            if(steve.getValue() > 21){
                System.out.println("Dealer busted! Win $" + bet);
                continue;
            }

            if(steve.getValue() >= user.getValue()){
                System.out.println("The dealer has a total of " + steve.getValue() + " and you have a total of " + user.getValue() + ". Dealer wins! You lost $" + bet);
                user.addChips(-bet);
            }
            else{
                System.out.println("The dealer has a total of " + steve.getValue() + " and you have a total of " + user.getValue() + ". You win! You won $" + bet);
                user.addChips(bet);
            }
        } while(true);
    }
}