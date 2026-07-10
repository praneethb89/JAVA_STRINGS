public class ReplaceWithUnderscore {
    public static void main(String[] args) {
        String name = "John Smith";
        String ans = "";
        for (int i = 0; i < name.length(); i++) {
            if (name.charAt(i) == ' ') {
                ans += '_';
                continue;
            }
            ans += name.charAt(i);
        }
        System.out.println(ans);
    }
}
