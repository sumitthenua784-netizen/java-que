public class FindMin {
    public static void main(String[] args) {
        int[] arr = {8, 3, 6, 1, 9};
        int min = arr[0];

        for (int n : arr) {
            if (n < min)
                min = n;
        }

        System.out.println("Minimum value: " + min);
    }
}
