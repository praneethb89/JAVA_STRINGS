public class GenerateEmployeeCode {
    public static void main(String[] args) {
        String name = "John Smith";
        String empId = "EMP-1023";

        String[] arr = name.split(" ");
        String initials = "" + arr[0].charAt(0) + arr[1].charAt(0);

        String id = empId.split("-")[1];

        String code = initials + id;
        System.out.println(code);
    }
}
