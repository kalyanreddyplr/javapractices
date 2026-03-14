package Strings;

package Strings;

public class StringBuilderRev {

    public static void main(String[] args) {

        String name = "KALYAN";

        StringBuilder b = new StringBuilder(name);

        b.reverse();  // reverse the string

        System.out.println("Original: " + name);
        System.out.println("Reversed: " + b.toString());
    }
}
