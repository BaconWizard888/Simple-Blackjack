import java.util.ArrayList;

public class Player {
    private double chips;
    private ArrayList<Card> hand;
    private final String name;

    public Player(String name){
        this.name = name;
        chips = 2000;
    }

    public double getChips() {
        return chips;
    }

    public ArrayList<Card> getHand() {
        return hand;
    }

    public String getName() {
        return name;
    }

    //make a random starting hand of 2 cards
    public void startHand(ArrayList<Card> deck){
        hand = new ArrayList<>();
        draw(deck);
        draw(deck);
    }

    //randomly draw a card
    public void draw(ArrayList<Card> deck){
        int index = (int) (Math.random() * deck.size());
        hand.add(deck.get(index));
        deck.remove(index);
    }

    //change the amount of money you have
    public void addChips(double chips){
        this.chips += chips;
    }

    //prints the cards in you hand
    public void printHand(){
        Card c;
        for(int i = 0; i < hand.size(); i++){
            c = hand.get(i);
            System.out.print(c.getFace() + " of " + c.getSuit());
            if(i != hand.size()-1){
                System.out.print(" and ");
            }
        }
    }

    //returns the total value of your hand
    public int getValue(){
        int answer = 0;
        for(Card c: hand){
            answer += c.getValue();
        }
        return answer;
    }

    //returns true if there is an ace in your hand
    public boolean hasAce(){
        for(Card c: hand){
            if(c.getValue() == 11) return true;
        }
        return false;
    }

    //returns the ace card
    public Card getAce(){
        for(Card c: hand){
            if(c.getValue() == 11) return c;
        }
        return new Card(-1, "This is unreachable in context", "Joker");
    }
}
