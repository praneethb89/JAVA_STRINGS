public class PasswordStrength {
    public static void main(String[] args) {
        String password = "John@123";
        String match = "^[A-Za-z0-9!@#$%^&*(),.?\\\":{}|<>]+$";
        if (password.length() < 8) {
            System.out.println("Password should contain minimum of 8 characters");
        }
        if (password.matches(match)) {
            System.out.println("Strong");
        } else {
            System.out.println("Weak");
        }
    }
}
