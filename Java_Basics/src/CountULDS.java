public class CountULDS {
    public static void main(String[] args) {
        String name = "John Smith";
        int upperCase = 0;
        int lowerCase = 0;
        int digits = 0;
        int specialCharacters = 0;

        for (char ch : name.toCharArray()) {
            if (Character.isUpperCase(ch)) {
                upperCase++;
            } else if (Character.isLowerCase(ch)) {
                lowerCase++;
            } else if (Character.isDigit(ch)) {
                digits++;
            } else {
                specialCharacters++;
            }
        }

        System.out.println("Uppercase: " + upperCase);
        System.out.println("Lowercase: " + lowerCase);
        System.out.println("Digits: " + digits);
        System.out.println("Special Characters: " + specialCharacters);
    }
}
