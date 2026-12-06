import java.util.HashMap;
import java.util.Map;

public class SecondHighestOccurringElement {

    public static void main(String[] args) {
        int[] arr = { 3, 6, 1, 4, 3, 1, 3, 9 };
        System.out.println(highestOccurringElement(arr));
    }

    public static int highestOccurringElement(int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int maxFrequency = 0;
        int secMax = 0;
        int result = arr[0];

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() > maxFrequency) {
                maxFrequency = entry.getValue();
                result = entry.getKey();
            }
        }

        return result;
    }
}
