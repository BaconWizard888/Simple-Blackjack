
import java.util.ArrayList;


public class Dealer extends Player{

    public Dealer(String name){
        super(name);
    }

    //return the card that the dealer shows
    public Card flop(){
        return super.getHand().get(0);
    }

    //returns true if the dealer has a natrual blackjack
    public boolean hasNatural(){
        return super.getValue() == 21;
    }

    //the playing process for the dealer
    public void descisions(ArrayList<Card> deck){
        ArrayList<Card> hand = super.getHand();
        while(super.getValue() < 17){
            super.draw(deck);
            if(super.getValue() > 21 && super.hasAce()){
                super.getAce().aceAsOne();
            }
        }
    }
}
