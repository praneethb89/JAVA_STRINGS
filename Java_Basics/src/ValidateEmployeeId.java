public class ValidateEmployeeId {
    public static void main(String[] args) {
        String id = "EMP-123";
        String match = "[A-Z]{3}-[0-9]{3}";
        if (id.matches(match)) {
            System.out.println("Valid");
        } else {
            System.out.println("Not Valid");
        }
    }
}
