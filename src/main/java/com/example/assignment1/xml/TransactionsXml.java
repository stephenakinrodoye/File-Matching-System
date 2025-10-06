package com.example.assignment1.xml;

import com.example.assignment1.domain.TransactionRecord;
import jakarta.xml.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@XmlRootElement(name = "transactions")
@XmlAccessorType(XmlAccessType.FIELD)
public class TransactionsXml {

    @XmlElement(name = "transaction")
    private List<TransactionRecord> transactions = new ArrayList<>();

    public List<TransactionRecord> getTransactions() { return transactions; }
    public void setTransactions(List<TransactionRecord> transactions) { this.transactions = transactions; }
}

