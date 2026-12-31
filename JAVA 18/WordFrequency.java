
import java.util.*;

public class WordFrequency {
    public static void main(String[] args) {

        String str = "The java program The fun";

        // Convert sentence into lowercase
        str = str.toLowerCase();

        // Split sentence into words
        String[] words = str.split("\\s+");

        // Create HashMap
        Map<String, Integer> map = new HashMap<>();

        // Count word frequency
        for (String word : words) {
            map.put(word, map.getOrDefault(word, 0) + 1);
        }

        // Display word count
        System.out.println("Word Frequency:");

        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " - " + entry.getValue());
        }

        // Find most repeated word
        String maxWord = "";
        int maxCount = 0;

        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                maxWord = entry.getKey();
            }
        }

        System.out.println("Most repeated word: " + maxWord);
    }
}
