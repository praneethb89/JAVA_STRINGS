public class ExtractDomain {
    public static void main(String[] args) {
        String mail = "john.smith@abc.com";
        int idx = mail.indexOf('@');
        System.out.println(mail.substring(idx + 1));
    }
}
