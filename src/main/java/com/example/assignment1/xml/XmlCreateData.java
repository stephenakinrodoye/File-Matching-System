package com.example.assignment1.xml;

import com.example.assignment1.domain.Account;
import com.example.assignment1.domain.TransactionRecord;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Marshaller;

import java.math.BigDecimal;
import java.nio.file.*;

public class XmlCreateData {
    private static final Path DATA_DIR = Paths.get("data");

    public static void main(String[] args) throws Exception {
        if (!Files.exists(DATA_DIR)) Files.createDirectories(DATA_DIR);

        // Master
        AccountsXml ax = new AccountsXml();
        ax.getAccounts().add(new Account(100, "Alan Jones", new BigDecimal("348.17")));
        ax.getAccounts().add(new Account(300, "Mary Smith", new BigDecimal("27.19")));
        ax.getAccounts().add(new Account(500, "Sam Sharp", new BigDecimal("0.00")));
        ax.getAccounts().add(new Account(700, "Suzy Green", new BigDecimal("-14.22")));

        // Transactions (including the Q2 extras for convenience – you may generate the Q1 set only if you wish)
        TransactionsXml tx = new TransactionsXml();
        tx.getTransactions().add(new TransactionRecord(100, new BigDecimal("27.14")));
        tx.getTransactions().add(new TransactionRecord(300, new BigDecimal("62.11")));
        tx.getTransactions().add(new TransactionRecord(400, new BigDecimal("100.56")));
        tx.getTransactions().add(new TransactionRecord(900, new BigDecimal("82.17")));
        tx.getTransactions().add(new TransactionRecord(300, new BigDecimal("83.89"))); // Q2
        tx.getTransactions().add(new TransactionRecord(700, new BigDecimal("80.78"))); // Q2
        tx.getTransactions().add(new TransactionRecord(700, new BigDecimal("1.53")));  // Q2

        JAXBContext ctx1 = JAXBContext.newInstance(AccountsXml.class);
        Marshaller m1 = ctx1.createMarshaller();
        m1.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);
        m1.marshal(ax, DATA_DIR.resolve("oldmast.xml").toFile());

        JAXBContext ctx2 = JAXBContext.newInstance(TransactionsXml.class);
        Marshaller m2 = ctx2.createMarshaller();
        m2.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);
        m2.marshal(tx, DATA_DIR.resolve("trans.xml").toFile());

        System.out.println("Created data/oldmast.xml and data/trans.xml");
    }
}

