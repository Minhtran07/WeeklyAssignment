import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args){
        String text = "Programming is not just about writing code; it is a way of thinking and solving complex problems. In today’s digital world, learning to program has become a fundamental skill, much like reading or writing. Whether it is a small script to automate a task or a massive system running a global business, software is everywhere!";
        String lowerCase = text.toLowerCase();
        String normalizeText = lowerCase.replaceAll("[\\p{Punct}]", "");
        String[] words   = normalizeText.split(" ");
        Map<String, Integer> wordCounts = new HashMap<>();
        for (String word : words){
            if (wordCounts.containsKey(word)){
                int cnt = wordCounts.get(word);
                wordCounts.put(word, cnt + 1);
            }
            else {
                wordCounts.put(word, 1);
            }
        }
        String mostFrequent = "";
        int maxCount = 0;
        List<String> uniqueWords = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : wordCounts.entrySet()){
            String currentWord = entry.getKey();
            int currentCount = entry.getValue();
            if (currentCount > maxCount){
                maxCount = currentCount;
                mostFrequent = currentWord;
            }
            if (currentCount == 1){
                uniqueWords.add(currentWord);
            }
        }
        System.out.println(normalizeText);
        System.out.println(wordCounts);
        System.out.println(uniqueWords);
    }
}
