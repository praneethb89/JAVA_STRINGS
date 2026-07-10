public class ValidateEmail {
    public static void main(String[] args) {
        String email = "praneeth-i@crimsonlogic.com";
        String match = "[a-zA-Z0-9+._-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
        if (email.matches(match)) {
            System.out.println("Valid");
        } else {
            System.out.println("Not Valid");
        }
    }
}
