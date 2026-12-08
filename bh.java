import java.util.HashMap;
import java.util.Map;

public class SecondMostFrequentElement {
    public static int secondMostFrequent(int[] nums) {
        Map<Integer, Integer> freqMap = new HashMap<>();
        for (int num : nums) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }

        int firstKey = Integer.MAX_VALUE;
        int firstFreq = 0;

        int secondKey = Integer.MAX_VALUE;
        int secondFreq = 0;

        for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
            int key = entry.getKey();
            int freq = entry.getValue();

            boolean beatsFirst = freq > firstFreq || (freq == firstFreq && key < firstKey);
            boolean beatsSecond = freq > secondFreq || (freq == secondFreq && key < secondKey);

            if (beatsFirst) {
                secondKey = firstKey;
                secondFreq = firstFreq;

                firstKey = key;
                firstFreq = freq;
            } else if (beatsSecond) {
                secondKey = key;
                secondFreq = freq;
            }
        }

        // If fewer than 2 distinct elements exist, no valid 2nd most frequent element exists
        return (secondFreq == 0) ? -1 : secondKey;
    }

    public static void main(String[] args) {
        System.out.println(secondMostFrequent(new int[]{1, 2, 2, 3, 3, 3})); // 2 (freq 2, after 3 with freq 3)
        System.out.println(secondMostFrequent(new int[]{4, 4, 5, 5, 6}));    // 5 (1st is 4 with freq 2, 2nd is 5 with freq 2)
    }
}