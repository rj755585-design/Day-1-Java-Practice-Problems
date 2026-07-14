import java.util.Arrays;

public class Problem2 {
    public static void main(String[] args) {

        int[] arr = {12, 35, 1, 10, 34, 1};

        Arrays.sort(arr);

        System.out.println("Second Largest Element: " + arr[arr.length - 2]);
    }
}