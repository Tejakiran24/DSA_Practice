import java.util.Arrays;

public class PowerSetLexicographic {

  
    static void generatePowerSet(char[] arr, int index, String current) {
        System.out.println(current);

        for (int i = index; i < arr.length; i++) {
            generatePowerSet(arr, i + 1, current + arr[i]);
        }
    }

    public static void main(String[] args) {

        String input = "abc";

        char[] arr = input.toCharArray();
        Arrays.sort(arr);

        System.out.println("Power Set in Lexicographic Order:");

        generatePowerSet(arr, 0, "");
    }
}
 