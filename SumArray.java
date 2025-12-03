public class SumArray {
    public static void main(String[] args) {
        int[] arr = {4, 2, 7, 1};
        int sum = 0;

        for (int num : arr) {
            sum += num;
        }

        System.out.println("Sum of array elements: " + sum);
    }
}
