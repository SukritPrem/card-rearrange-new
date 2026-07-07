package data;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Detail {
    private String cardNumber;
    private String accountNumber;
    private String balance;

    @JsonProperty("expire-date")
    private String expireDate;

    public Detail() {
    }

    public Detail(String cardNumber, String balance,String expireDate) {
        this.cardNumber = cardNumber;
        this.balance = balance;
        this.expireDate = expireDate;
    }



    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public String getBalance() {
        return balance;
    }

    public void setBalance(String balance) {
        this.balance = balance;
    }

    public String getExpireDate() {
        return expireDate;
    }

    public void setExpireDate(String expireDate) {
        this.expireDate = expireDate;
    }
}
