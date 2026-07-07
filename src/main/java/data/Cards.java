package data;

import java.util.List;

public class Cards {
    int cardTotal;
    List<CardDetail> c;

    Cards(){

    }

    // Getters and setters
    public int getCardTotal() { return cardTotal; }
    public void setCardTotal(int cardTotal) { this.cardTotal = cardTotal; }

    public List<CardDetail> getCards() { return c; }
    public void setCards( List<CardDetail> cards) { this.c = cards; }
}
