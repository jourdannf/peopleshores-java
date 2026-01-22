package iofilehandling;

import java.io.BufferedReader;
import java.io.IOError;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

public class InputOutput {
    public static void main(String[] args) {
        String filePath = "C:\\Users\\JourdannFraser\\IdeaProjects\\JourdannFraser\\src\\main\\java\\iofilehandling\\Alice.txt";

        System.out.println("Word count: " + wordCount(filePath));

        Map<String, Integer> wordFreq = wordFrequency(filePath);

        System.out.println("Frequency of the word \"half\": " + wordFreq.get("half"));
        System.out.println("Frequency of the word \"what\": " + wordFreq.get("what"));
    }

    public static int wordCount(String filePath) {
        List<String> allWords = getAllWords(filePath);

        if (allWords == null) {
            return 0;
        }

        return allWords.size();
    }

    public static Map<String, Integer> wordFrequency(String filePath) {
        Map<String, Integer> wordFrequency = new HashMap<>();

        List<String> allWords = getAllWords(filePath);

        if (allWords == null) {
            return null;
        }

        for (String word: allWords) {
            word = word.toLowerCase();

            if (!wordFrequency.containsKey(word)) {
                wordFrequency.put(word, 1);
                continue;
            }

            wordFrequency.replace(word, wordFrequency.get(word) + 1);
        }

        return wordFrequency;
    }

    public static List<String> getAllWords(String filePath) {
        List<String> allWords = new ArrayList<>();

        try (BufferedReader br = Files.newBufferedReader(Paths.get(filePath))) {
            String line = br.readLine();
            int wordCount = 0;

            while (line != null) {
                String[] words = line.trim().replaceAll("[.,?!]", "").split("\\s+");
                if (words[0].isEmpty()) {
                    line = br.readLine();
                    continue;
                }

                allWords.addAll(Arrays.asList(words));
                line = br.readLine();
            }

            return allWords;
        }catch (IOException e) {
            System.out.println(e.getMessage());
            return null;
        }
    }
}
