import java.util.HashMap;

public class AnagramMap {
    public static void main(String[] args) {
        String baseWord = "electricity";

        System.out.println("TRUE CASES:");
        System.out.println(baseWord + " | " + "electric" + " -> " + isAnagram(baseWord, "electric"));
        System.out.println(baseWord + " | " + "city" + " -> " + isAnagram(baseWord, "city"));
        System.out.println(baseWord + " | " + "tet" + " -> " + isAnagram(baseWord, "tet"));
        System.out.println(baseWord + " | " + "let" + " -> " + isAnagram(baseWord, "let"));
        System.out.println(baseWord + " | " + "tree" + " -> " + isAnagram(baseWord, "tree"));
        System.out.println(baseWord + " | " + "critic" + " -> " + isAnagram(baseWord, "critic"));
        System.out.println();

        System.out.println("FALSE CASES:");
        System.out.println(baseWord + " | " + "tot" + " -> " + isAnagram(baseWord, "tot"));
        System.out.println(baseWord + " | " + "tet " + " -> " + isAnagram(baseWord, "tet "));
        System.out.println(baseWord + " | " + "teeeet" + " -> " + isAnagram(baseWord, "teeeet"));
        System.out.println(baseWord + " | " + " toot" + " -> " + isAnagram(baseWord, " toot"));
        System.out.println(baseWord + " | " + "1tot" + " -> " + isAnagram(baseWord, "1tot"));
        System.out.println(isAnagram(baseWord, "electricityy"));


    }


    public static boolean isAnagram(String word, String anagram) {
        if (word == null || anagram == null) {
            return false;
        }
        if (word.isBlank() || anagram.isBlank()) {
            return false;
        }
        //word = word.trim();
        //anagram = anagram.trim();
        if (anagram.length() > word.length()) {
            return false;
        }
        word = word.toLowerCase();
        anagram = anagram.toLowerCase();
        HashMap <Character, Integer> wordMap = new HashMap<>();
        for (char c : word.toCharArray()) {
            wordMap.put(c, wordMap.getOrDefault(c, 0) + 1);
        }
        for (char c : anagram.toCharArray()) {
            Integer letterCount = wordMap.get(c);
            if (letterCount == null || letterCount == 0) {
                return false;
            }
            wordMap.put(c, letterCount - 1);
        }
        return true;
    }
}
