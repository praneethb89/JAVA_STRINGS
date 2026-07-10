public class Palindrome {
    public static void main(String[] args) {
        String name = "Madam";
        name = name.toLowerCase();
        int start = 0;
        int end = name.length() - 1;
        while (start < end) {
            if (name.charAt(start) != name.charAt(end)) {
                System.out.println("Not Palindrome");
            } else {
                System.out.println("Palindrome");
                break;
            }
            start++;
            end--;
        }
    }
}
