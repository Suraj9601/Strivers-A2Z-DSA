public class CheckIfArrayIsSortedAndRotated {

    public static boolean isSortedAndRotated(int[] arr) {
        int count = 0;

        for (int i = 0; i < arr.length-1; i++) {
            if(arr[i] > arr[i+1]) {
                count++;
            }
        }

        if(count == 0) {
            return true;
        }
        else if(count == 1 && arr[0] > arr[arr.length - 1]) {
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        int[] arr = {4,5,1,2,3};
        System.out.println(isSortedAndRotated(arr));
    }
}