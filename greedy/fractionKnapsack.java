//package greedy;

import java.util.Arrays;

public class fractionKnapsack {
    static class compare implements Comparable<compare> {
        int value;
        int weight;

        compare(int item, int weight) {
            this.value = item;  // ✅ Corrected assignment
            this.weight = weight;
        }

        public int compareTo(compare t) {
            double r1 = (double) this.value / this.weight; // ✅ Fixed integer division
            double r2 = (double) t.value / t.weight;
            return Double.compare(r2, r1); // ✅ Sorting in descending order
        }
    }

    private static double profit(int[][] arr, int capacity) {
        compare[] items = new compare[arr.length];

        // Convert 2D array to object array
        for (int i = 0; i < arr.length; i++) {
            items[i] = new compare(arr[i][0], arr[i][1]);
        }

        // Sort items based on value-to-weight ratio
        Arrays.sort(items);

        double totalProfit = 0.0;

        for (compare item : items) {
            if (capacity >= item.weight) {
                // Take full item
                capacity -= item.weight;
                totalProfit += item.value;
            } else {
                // Take fraction of item
                totalProfit += ((double) item.value / item.weight) * capacity;
                break;
            }
        }

        return totalProfit;
    }

    public static void main(String[] args) {
        int[][] arr = { { 100, 20 }, { 60, 10 }, { 120, 30 } };
        int capacity = 50;
        System.out.println(profit(arr, capacity)); // ✅ Should return 240.0
    }
}
