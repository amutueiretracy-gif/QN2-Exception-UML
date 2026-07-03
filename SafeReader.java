
package qn2.exceptions;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class SafeReader {
    public static void main(String[] args) {
        try (BufferedReader reader = new BufferedReader(new FileReader("data.txt"))) {
            System.out.println(reader.readLine());
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}