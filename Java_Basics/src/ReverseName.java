public class ReverseName {
    public static void main(String[] args) {
        String name = "John Smith";
        char[] arr = name.toCharArray();
        int start = 0;
        int end = name.length() - 1;
        while (start < end) {
            char temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
        System.out.println(new String(arr));
    }
}
