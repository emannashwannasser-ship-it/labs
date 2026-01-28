package assignment_1;

import java.util.Arrays;

public class Q3_RemoveSpecificElement {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int element = 3;

        int[] newArr = Arrays.stream(arr)
                .filter(x -> x != element)
                .toArray();

        System.out.println(Arrays.toString(newArr));
    }
}
