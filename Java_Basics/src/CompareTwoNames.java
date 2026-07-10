public class CompareTwoNames {
    public static void main(String[] args) {
        String name1 = "Java";
        String name2 = new String("Java");

        boolean isEqualMethod = name1.equals(name2);
        boolean isSameReference = (name1 == name2);

        System.out.println("equals() = " + isEqualMethod + ", == = " + isSameReference);
    }
}
