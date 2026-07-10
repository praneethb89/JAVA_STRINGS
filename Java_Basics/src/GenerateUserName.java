public class GenerateUserName {
    public static void main(String[] args) {
        String name = "John Smith";
        System.out.println(name.replace(" ", ".").toLowerCase());
        String username = String.join(".", name.toLowerCase().split(" "));
        System.out.println(username);
    }
}
