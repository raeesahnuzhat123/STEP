package week1.Practice;

import java.util.*;

public class TextProcessor {

    public static String cleanInput(String input) {
        if (input == null || input.trim().isEmpty()) return "";
        input = input.replaceAll("\\s+", " ");
        return input.substring(0, 1).toUpperCase() + input.substring(1);
    }

    public static void analyzeText(String text) {
        int charCount = text.replace(" ", "").length();
        int wordCount = text.split("\\s+").length;
        int sentenceCount = text.split("[.!?]").length;

        String[] words = text.split("\\W+");
        String longest = "";
        for (String w : words) {
            if (w.length() > longest.length()) longest = w;
        }

        Map<Character, Integer> freq = new HashMap<>();
        for (char c : text.toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                freq.put(c, freq.getOrDefault(c, 0) + 1);
            }
        }

        char common = ' ';
        int max = 0;
        for (Map.Entry<Character, Integer> e : freq.entrySet()) {
            if (e.getValue() > max) {
                max = e.getValue();
                common = e.getKey();
            }
        }

        System.out.println("\n--- TEXT ANALYSIS ---");
        System.out.println("Characters: " + charCount);
        System.out.println("Words: " + wordCount);
        System.out.println("Sentences: " + sentenceCount);
        System.out.println("Longest word: " + longest);
        System.out.println("Most common char: " + common + " (" + max + ")");
    }

    public static String[] getWordsSorted(String text) {
        String[] words = text.toLowerCase().split("\\W+");
        Arrays.sort(words);
        return words;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== TEXT PROCESSOR ===");
        String input = sc.nextLine();
        String cleaned = cleanInput(input);

        if (cleaned.isEmpty()) {
            System.out.println("Invalid input");
            sc.close();
            return;
        }

        analyzeText(cleaned);

        String[] sorted = getWordsSorted(cleaned);
        System.out.println("\n--- WORDS ---");
        for (String w : sorted) {
            if (!w.isEmpty()) System.out.print(w + " ");
        }

        System.out.println("\n\nSearch word:");
        String search = sc.nextLine().toLowerCase();
        boolean found = Arrays.asList(sorted).contains(search);
        System.out.println(found ? "Found" : "Not found");

        sc.close();
    }
}
