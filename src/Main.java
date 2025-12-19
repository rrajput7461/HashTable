import java.util.HashSet;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();
        String[] words = sentence.toLowerCase().split(" ");
        HashTable<String, Integer> table = new HashTable<>(10);
        HashSet<String> uniqueWords = new HashSet<>();
        for (String word : words) {
            uniqueWords.add(word);
            Integer count = table.get(word);
            if (count == null) {
                table.put(word, 1);
            } else {
                table.put(word, count + 1);
            }
        }
        System.out.println("\nWord Frequencies:");
        for (String word : uniqueWords) {
            System.out.println(word + " = " + table.get(word));
        }
        sc.close();
    }
}
