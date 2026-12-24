public class Main {

    public static int knapsack01(int W, int[] weights, int[] values) {
        int n = values.length;
        int[] dp = new int[W + 1];

        for (int i = 0; i < n; i++) {

            for (int w = W; w >= weights[i]; w--) {
                dp[w] = Math.max(dp[w], values[i] + dp[w - weights[i]]);
            }
            for (int w = 0; w <= W; w++) {
                System.out.print(dp[w] + "\t");
            }
            System.out.println();
        }

        return dp[W];
    }

    public static void main(String[] args) {
        int W = 15;
        int[] weights = {2, 3, 4, 5, 9};
        int[] values = {3, 4, 5, 8, 10};

        long startTime = System.nanoTime();
        int maxValue = knapsack01(W, weights, values);
        long endTime = System.nanoTime();
        long elapsedNano = endTime - startTime;
        double elapsedMilli = elapsedNano / 1_000_000.0;
        double elapsedMicro = elapsedNano / 1_000.0;


        System.out.println("أقصى قيمة ممكنة: " + maxValue);
        System.out.printf("الوقت المستهلك: %.4f ms (%.2f ميكروثانية)%n", elapsedMilli, elapsedMicro);
    }
}