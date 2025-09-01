import java.util.*;

public class Q2 {

    // Custom getLength() without using .length()
    public static int getLength(String s) {
        int c = 0;
        try {
            while (true) {
                s.charAt(c);
                c++;
            }
        } catch (Exception e) {}
        return c;
    }

    // Custom split() without using built-in split()
    public static String[] customSplit(String text) {
        int len = getLength(text), spaces = 1;

        // Count spaces to determine number of words
        for (int i = 0; i < len; i++) {
            if (text.charAt(i) == ' ') spaces++;
        }

        String[] words = new String[spaces];
        int wi = 0;
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < len; i++) {
            char c = text.charAt(i);
            if (c == ' ') {
                words[wi++] = sb.toString();
                sb.setLength(0); // reset StringBuilder
            } else {
                sb.append(c);
            }
        }
        words[wi] = sb.toString(); // last word
        return words;
    }

    // Compare two string arrays
    public static boolean compareArrays(String[] a, String[] b) {
        if (a.length != b.length) return false;
        for (int i = 0; i < a.length; i++) {
            if (!a[i].equals(b[i])) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String input = sc.nextLine();

        // Built-in split
        String[] builtIn = input.split(" ");

        // Custom split
        String[] custom = customSplit(input);

        // Print results
        System.out.println("\n--- Built-in split() ---");
        for (String w : builtIn) System.out.println(w);

        System.out.println("\n--- Custom split() ---");
        for (String w : custom) System.out.println(w);

        System.out.println("\nComparison Result: " +
            (compareArrays(builtIn, custom) ? "Arrays are identical" : "Arrays differ"));

        sc.close();
    }
}
