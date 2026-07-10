import java.util.Arrays;

public class SortNames {
    public static void main(String[] args) {
        String[] names = {"John", "Alice", "David"};

        Arrays.sort(names);

        System.out.println(String.join(", ", names));
    }
}
