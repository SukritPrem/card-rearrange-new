package data;

import java.util.List;

public class Account {
    private String accountNumber;
    private List<Product> products;

    public Account() {
    }
    public Account(String accountNumber,List<Product> products){
        this.accountNumber = accountNumber;
        this.products = products;
    }

    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String totalBalance) { this.accountNumber = accountNumber; }

    public List<Product> getDetails() { return products; }
    public void setProducts(List<Product> products) { this.products = products; }
}
