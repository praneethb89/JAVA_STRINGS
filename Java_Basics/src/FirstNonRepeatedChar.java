public class FirstNonRepeatedChar {
    public static void main(String[] args) {
        String word = "swiss";
        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            if (word.indexOf(ch) == word.lastIndexOf(ch)) {
                System.out.println(ch);
                break;
            }
        }
    }
}
