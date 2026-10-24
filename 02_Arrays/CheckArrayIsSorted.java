public class CheckArrayIsSorted {
    public static void main(String[] args) {
        int[] arr = {1,1,3,4};
        System.out.println(isSorted(arr));
    }

    public static boolean isSorted(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if(arr[i-1] > arr[i]) {
                return false;
            }
        }
        return true;
    }
}
