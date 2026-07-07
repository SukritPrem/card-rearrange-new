package data;

import java.util.List;

public class Output {
    String totalAccount;
    List<Account> accounts;
    public Output() {
    }
    public Output(String totalAccount,List<Account> accounts){
        this.totalAccount = totalAccount;
        this.accounts = accounts;
    }

    public String getTotalAccount() { return totalAccount; }
    public void setTotalAccount(String totalAccount) { this.totalAccount = totalAccount; }

    public List<Account> getAccounts() { return accounts; }
    public void setAccounts(List<Account> accounts) { this.accounts = accounts; }
}
