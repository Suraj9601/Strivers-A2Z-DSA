class LinearSearch {
    public static int linearSearch(int nums[], int target) {
        for(int i = 0; i < nums.length; i++) {
            if(nums[i] == target) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {4,6,7,1,9,5};
        System.out.println(linearSearch(arr, 7));
    }
}