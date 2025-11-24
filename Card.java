public class Card {
    private int value;
    private final String suit;
    private final String face;

    public Card(int value, String suit, String face){
        this.value = value;
        this.suit = suit;
        this.face = face;
    }

    public String getSuit() {
        return suit;
    }

    public int getValue() {
        return value;
    }

    public String getFace() {
        return face;
    }

    //switch the value of an ace from 11 to 1
    public void aceAsOne(){
        value = 1;
    }
}
