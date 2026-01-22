package iofilehandling;

import java.io.BufferedReader;
import java.io.IOError;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class InputOutput {
    public static void main(String[] args) {
        try (BufferedReader br = Files.newBufferedReader(Paths.get("C:\\Users\\JourdannFraser\\IdeaProjects\\JourdannFraser\\src\\main\\java\\iofilehandling\\Alice.txt"))) {
            String line = br.readLine();
            int wordCount = 0;

            while (line != null) {
                String[] words = line.trim().replaceAll("[.,?!]", "").split("\\s+");
                if (words[0].isEmpty()) {
                    line = br.readLine();
                    continue;
                }
                wordCount += words.length;

                line = br.readLine();
            }

            System.out.println("Word Count: " + wordCount);
        }catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
