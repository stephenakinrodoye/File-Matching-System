package com.example.assignment1.io;

import com.example.assignment1.domain.Account;

import java.io.IOException;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.nio.file.*;
import java.util.*;

public class FileMatchMultiple {

    private static final Path DATA_DIR = Paths.get("data");
    private static final Path OLD_MAST = DATA_DIR.resolve("oldmast.txt");
    private static final Path TRANS = DATA_DIR.resolve("trans.txt");
    private static final Path NEW_MAST = DATA_DIR.resolve("newmast.txt");
    private static final Path LOG = DATA_DIR.resolve("log.txt");

    public static void main(String[] args) throws IOException {
        if (!Files.exists(DATA_DIR)) Files.createDirectories(DATA_DIR);

        // Append additional transactions (Fig.3) to trans.txt per Q2
        appendAdditionalTransactions();

        matchMultiple();
        System.out.println("Completed multi-transaction match. See data/newmast.txt and data/log.txt");
    }

    private static void appendAdditionalTransactions() throws IOException {
        List<String> extra = List.of(
                "300 83.89",
                "700 80.78",
                "700 1.53"
        );
        Files.write(TRANS, extra, StandardOpenOption.APPEND, StandardOpenOption.CREATE);
    }

    public static void matchMultiple() throws IOException {
        List<Account> masters = readMaster(OLD_MAST);

        // Aggregate transactions by account
        Map<Integer, BigDecimal> txMap = new TreeMap<>();
        for (String line : Files.readAllLines(TRANS)) {
            String[] parts = line.trim().split("\\s+");
            int acct = Integer.parseInt(parts[0]);
            BigDecimal amt = new BigDecimal(parts[1]);
            txMap.merge(acct, amt, BigDecimal::add);
        }

        try (PrintWriter out = new PrintWriter(Files.newBufferedWriter(NEW_MAST));
             PrintWriter log = new PrintWriter(Files.newBufferedWriter(LOG))) {

            Set<Integer> seen = new HashSet<>();

            for (Account a : masters) {
                int acct = a.getAccountNumber();
                if (txMap.containsKey(acct)) {
                    a.setBalance(a.getBalance().add(txMap.get(acct)));
                    seen.add(acct);
                }
                out.println(formatAccount(a));
            }

            // Any remaining tx accounts are unmatched
            for (Map.Entry<Integer, BigDecimal> e : txMap.entrySet()) {
                if (!seen.contains(e.getKey())) {
                    log.println("Unmatched transaction record for account number " + e.getKey());
                }
            }
        }
    }

    private static List<Account> readMaster(Path path) throws IOException {
        List<Account> list = new ArrayList<>();
        for (String line : Files.readAllLines(path)) {
            String[] parts = line.trim().split("\\s+");
            int acct = Integer.parseInt(parts[0]);
            String name = parts[1] + " " + parts[2];
            BigDecimal bal = new BigDecimal(parts[3]);
            list.add(new Account(acct, name, bal));
        }
        return list;
    }

    private static String formatAccount(Account a) {
        return String.format(Locale.US, "%d %s %.2f",
                a.getAccountNumber(), a.getName(), a.getBalance());
    }
}

