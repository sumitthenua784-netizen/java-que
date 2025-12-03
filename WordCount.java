
public class WordCount {
    public static void main(String[] args) {
        String sentence = "Java is a powerful language";
        String[] words = sentence.trim().split(" ");
        System.out.println("Word count: " + words.length);
    }
}