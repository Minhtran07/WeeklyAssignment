import java.util.Map;
import java.util.HashMap;
public class WordCounter {
    private Map<String, Integer> wordMaps;

    public WordCounter(){
        this.wordMaps = new HashMap<>();
    }
    public void analyze(String text){
        String normalizeText = text.toLowerCase().replace(".","").replace(",","");
        String[] words = normalizeText.split(" ");
        for (String word : words){
            if (wordMaps.containsKey(word)){
                int wordCount = wordMaps.get(word);
                wordMaps.put(word,wordCount + 1);
            }
            else{
                wordMaps.put(word,1);
            }
        }
    }
    public void displayResult(){
        for (Map.Entry<String, Integer> entry : wordMaps.entrySet()){
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
        String mostFrequent = "";
        int maxCount = 0;
        for (Map.Entry<String,Integer> entry: wordMaps.entrySet()){
            if (entry.getValue() > maxCount){
                maxCount = entry.getValue();
                mostFrequent = entry.getKey();
            }
        }
        System.out.println(" most frequent: " + mostFrequent + " " + maxCount + " times");
    }
    public static void main(String[] args){
        WordCounter counter = new WordCounter();
        String text = "Hello world. This is a java program. Hello java, hello world.";
        counter.analyze(text);
        counter.displayResult();
    }
}
