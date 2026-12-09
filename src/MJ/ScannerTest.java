package MJ;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ScannerTest {
    public static void main(String[] args) {
        try {
            Scanner.init(new BufferedReader(new FileReader("tests/scanner_test.mj")));
            Token t;
            do {
                t = Scanner.next();
                System.out.println(t);
            } while (t.kind != Token.eof);
        } catch (IOException e) {
            System.out.println("Error reading test file: " + e.getMessage());
        }
    }
}