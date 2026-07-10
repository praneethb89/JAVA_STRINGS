public class FrequentCharacter {
    public static void main(String[] args) {
        String word = "programming";
        int[] arr = new int[26];
        for (char ch : word.toCharArray()) {
            arr[ch - 'a']++;
        }
        int max = 0;
        int ans = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
                ans = i;
            }
        }
        char res = (char) (ans + 'a');
        System.out.println(res);
    }
}
