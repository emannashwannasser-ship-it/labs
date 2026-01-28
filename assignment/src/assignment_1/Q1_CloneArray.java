package assignment_1;

public class Q1_CloneArray {
    public static void main(String[] args) {
        int[] original = {1, 2, 3, 4, 5};
        int[] clone = original.clone();

        for (int i : clone) {
            System.out.print(i + " ");
        }
    }
}

