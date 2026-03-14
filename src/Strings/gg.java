package Strings;

public class gg {

    public static void main(String[] args) {

        String name = "Kalyan reddy Reddy virat main Java";

        String[] arr = name.split(" ");

        String result = "";

        for (String aa : arr) {

            char first = aa.charAt(0);
            String rest = aa.substring(1);

            if (Character.isLowerCase(first)) {
                first = Character.toUpperCase(first);
            } else {
                first = Character.toLowerCase(first);
            }

            result = result + first + rest + " ";
        }

        System.out.println(result);
    }
}