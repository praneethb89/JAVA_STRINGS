import java.util.HashSet;
import java.util.Set;

public class DuplicateMail {
    public static void main(String[] args) {
        String[] mails = {"john@gmail.com", "mary@gmail.com", "john@gmail.com"};
        Set<String> set = new HashSet<>();
        for (String s : mails) {
            if (set.contains(s)) {
                System.out.println("Duplicate found");
            }
            set.add(s);
        }
    }
}
