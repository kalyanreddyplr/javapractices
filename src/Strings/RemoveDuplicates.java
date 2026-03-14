package Strings;


import java.lang.StringBuilder;
public class RemoveDuplicates {

    public static void main(String[] args) {

        String str = "programming";
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            // check if character already exists in result
            if (result.indexOf(String.valueOf(ch)) == -1) {
                result.append(ch);
            }
        }

        System.out.println("After removing duplicates: " + result);
    }
}
