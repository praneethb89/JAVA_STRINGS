public class CountVowels {
    public static void main(String[] args) {
        String name = "Praneeth";
        String ans = "";
        for (int i = 0; i < name.length(); i++) {
            if ("aeiouAEIOU".contains(String.valueOf(name.charAt(i)))) {
                ans += name.charAt(i);
            }
        }
        System.out.println(ans.length());
    }
}
