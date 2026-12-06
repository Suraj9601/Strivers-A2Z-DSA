public class SecondLargestElement {
    public static void main(String[] args) {
        int[] arr = {4};
        System.out.println(secondLargest(arr));
    }

    public static int secondLargest(int[] arr) {
        int max = Integer.MIN_VALUE;
        int sec = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if(arr[i] > max) {
                sec = max;
                max = arr[i];
            }

            if(arr[i] < max && arr[i] > sec) {
                sec = arr[i];
            }
        }
        return sec;
    }
}