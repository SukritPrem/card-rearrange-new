package data;

import java.util.List;

public class Product {
    private String name;
    private String totalBalance;
    private List<Detail> details;

    public Product() {
    }
    public Product(String name,String totalBalance,List<Detail> details){
        this.name = name;
        this.totalBalance = totalBalance;
        this.details = details;
    }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getTotalBalance() { return totalBalance; }
    public void setTotalBalance(String totalBalance) { this.totalBalance = totalBalance; }

    public List<Detail> getDetails() { return details; }
    public void setDetails(List<Detail> details) { this.details = details; }
}
