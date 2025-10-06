package com.example.assignment1.xml;

import com.example.assignment1.domain.Account;
import com.example.assignment1.domain.TransactionRecord;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;

import java.io.PrintWriter;
import java.math.BigDecimal;
import java.nio.file.*;
import java.util.*;

public class XmlFileMatch {
    private static final Path DATA_DIR = Paths.get("data");
    private static final Path OLD_MAST_XML = DATA_DIR.resolve("oldmast.xml");
    private static final Path TRANS_XML = DATA_DIR.resolve("trans.xml");
    private static final Path NEW_MAST_XML = DATA_DIR.resolve("newmast.xml");
    private static final Path LOG_XML = DATA_DIR.resolve("log-xml.txt");

    public static void main(String[] args) throws Exception {
        if (!Files.exists(DATA_DIR)) Files.createDirectories(DATA_DIR);
        matchXml();
        System.out.println("Completed XML file match. See data/newmast.xml and data/log-xml.txt");
    }

    public static void matchXml() throws Exception {
        JAXBContext masterCtx = JAXBContext.newInstance(AccountsXml.class);
        Unmarshaller um1 = masterCtx.createUnmarshaller();
        AccountsXml ax = (AccountsXml) um1.unmarshal(OLD_MAST_XML.toFile());

        JAXBContext txCtx = JAXBContext.newInstance(TransactionsXml.class);
        Unmarshaller um2 = txCtx.createUnmarshaller();
        TransactionsXml tx = (TransactionsXml) um2.unmarshal(TRANS_XML.toFile());

        // Aggregate transactions by account (handles multiple)
        Map<Integer, BigDecimal> txMap = new TreeMap<>();
        for (TransactionRecord tr : tx.getTransactions()) {
            txMap.merge(tr.getAccountNumber(), tr.getAmount(), BigDecimal::add);
        }

        List<Account> updated = new ArrayList<>(ax.getAccounts());
        Set<Integer> seen = new HashSet<>();
        try (PrintWriter log = new PrintWriter(Files.newBufferedWriter(LOG_XML))) {
            for (Account a : updated) {
                int acct = a.getAccountNumber();
                if (txMap.containsKey(acct)) {
                    a.setBalance(a.getBalance().add(txMap.get(acct)));
                    seen.add(acct);
                }
            }
            // remaining tx accounts are unmatched
            for (Integer acct : txMap.keySet()) {
                if (!seen.contains(acct)) {
                    log.println("Unmatched transaction record for account number " + acct);
                }
            }
        }

        AccountsXml out = new AccountsXml();
        out.setAccounts(updated);
        JAXBContext outCtx = JAXBContext.newInstance(AccountsXml.class);
        Marshaller mar = outCtx.createMarshaller();
        mar.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);
        mar.marshal(out, NEW_MAST_XML.toFile());
    }
}

