package DAY2;

public class SlidingWindow {
    public static void main(String[] args) {
        int[] arr = { 1, 3, 5, 7, 9 };
        int k = 4;
        int left = 0, sum = 0, maxsum = 0;

        for (int right = 0; right < arr.length; right++) {
            sum += arr[right];

            if (right - left + 1 == k) {
                maxsum = Math.max(maxsum, sum);

                sum -= arr[left];
                left++;
            }
        }
        System.out.println("Max Sum:" + maxsum);
    }
}
