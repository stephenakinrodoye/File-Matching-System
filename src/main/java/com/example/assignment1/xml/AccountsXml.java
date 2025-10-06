package com.example.assignment1;

import com.example.assignment1.domain.Account;
import jakarta.xml.bind.annotation.*;

        import java.util.ArrayList;
import java.util.List;

@XmlRootElement(name = "accounts")
@XmlAccessorType(XmlAccessType.FIELD)
public class AccountsXml {

    @XmlElement(name = "account")
    private List<Account> accounts = new ArrayList<>();

    public List<Account> getAccounts() { return accounts; }
    public void setAccounts(List<Account> accounts) { this.accounts = accounts; }
}

