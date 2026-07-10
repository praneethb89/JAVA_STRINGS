public class MaskEmail {
    public static void main(String[] args) {
        String mail = "john.smith@abc.com";
        int index = mail.indexOf('@');

        String result = mail.substring(0, 2)
                + mail.substring(2, index).replaceAll(".", "*")
                + mail.substring(index);

        System.out.println(result);
    }
}