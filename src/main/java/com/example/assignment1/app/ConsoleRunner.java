package com.example.assignment1.app;

import com.example.assignment1.io.CreateData;
import com.example.assignment1.io.FileMatch;
import com.example.assignment1.io.FileMatchMultiple;
import com.example.assignment1.xml.XmlCreateData;
import com.example.assignment1.xml.XmlFileMatch;

public class ConsoleRunner {
    public static void main(String[] args) throws Exception {
        if (args.length == 0) {
            System.out.println("""
                Usage:
                  create-text           - generate oldmast.txt & trans.txt
                  match-single          - Q1 (single transaction per account)
                  match-multiple        - Q2 (multiple transactions per account)
                  create-xml            - generate oldmast.xml & trans.xml
                  match-xml             - Q3 (XML file match with multiple transactions)
                """);
            return;
        }
        switch (args[0]) {
            case "create-text" -> CreateData.main(new String[]{});
            case "match-single" -> FileMatch.main(new String[]{});
            case "match-multiple" -> FileMatchMultiple.main(new String[]{});
            case "create-xml" -> XmlCreateData.main(new String[]{});
            case "match-xml" -> XmlFileMatch.main(new String[]{});
            default -> System.out.println("Unknown command: " + args[0]);
        }
    }
}

