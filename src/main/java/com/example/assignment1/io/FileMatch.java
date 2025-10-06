package com.example.assignment1.io;

import com.example.assignment1.domain.Account;
import com.example.assignment1.domain.TransactionRecord;
import java.io.*;
import java.math.BigDecimal;
import java.nio.file.*;
import java.util.*;

public class FileMatch {

    private static final Path DATA_DIR = Paths.get("data");
    private static final Path OLD_MAST = DATA_DIR.resolve("oldmast.txt");
    private static final Path TRANS = DATA_DIR.resolve("trans.txt");
    private static final Path NEW_MAST = DATA_DIR.resolve("newmast.txt");
    private static final Path LOG = DATA_DIR.resolve("log.txt");

    public static void main(String[] args) throws IOException {
        if (!Files.exists(DATA_DIR)) Files.createDirectories(DATA_DIR);
        matchSingle();
        System.out.println("Completed single-file match. See data/newmast.txt and data/log.txt");
    }

    public static void matchSingle() throws IOException {
        List<Account> masters = readMaster(OLD_MAST);
        List<TransactionRecord> txs = readTransactions(TRANS);

        // Both files are assumed sorted by account number (as per spec)
        try (PrintWriter out = new PrintWriter(Files.newBufferedWriter(NEW_MAST));
             PrintWriter log = new PrintWriter(Files.newBufferedWriter(LOG))) {

            int i = 0, j = 0;
            while (i < masters.size() && j < txs.size()) {
                int mAcc = masters.get(i).getAccountNumber();
                int tAcc = txs.get(j).getAccountNumber();
                if (mAcc == tAcc) {
                    masters.get(i).combine(txs.get(j));
                    out.println(formatAccount(masters.get(i)));
                    i++; j++;
                } else if (mAcc < tAcc) {
                    out.println(formatAccount(masters.get(i)));
                    i++;
                } else {
                    log.println("Unmatched transaction record for account number " + tAcc);
                    j++;
                }
            }
            while (i < masters.size()) {
                out.println(formatAccount(masters.get(i++)));
            }
            while (j < txs.size()) {
                log.println("Unmatched transaction record for account number " + txs.get(j++).getAccountNumber());
            }
        }
    }

    private static List<Account> readMaster(Path path) throws IOException {
        List<Account> list = new ArrayList<>();
        for (String line : Files.readAllLines(path)) {
            String[] parts = line.trim().split("\\s+");
            // Expected: acct name1 name2 balance (names can be 2 tokens as per samples)
            int acct = Integer.parseInt(parts[0]);
            String name = parts[1] + " " + parts[2];
            BigDecimal bal = new BigDecimal(parts[3]);
            list.add(new Account(acct, name, bal));
        }
        return list;
    }

    private static List<TransactionRecord> readTransactions(Path path) throws IOException {
        List<TransactionRecord> list = new ArrayList<>();
        for (String line : Files.readAllLines(path)) {
            String[] parts = line.trim().split("\\s+");
            int acct = Integer.parseInt(parts[0]);
            BigDecimal amt = new BigDecimal(parts[1]);
            list.add(new TransactionRecord(acct, amt));
        }
        return list;
    }

    private static String formatAccount(Account a) {
        return String.format(Locale.US, "%d %s %.2f",
                a.getAccountNumber(), a.getName(), a.getBalance());
    }
}
