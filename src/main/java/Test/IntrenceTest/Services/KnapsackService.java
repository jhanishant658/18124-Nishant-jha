package Test.IntrenceTest.Services;

import java.util.List;

import Test.IntrenceTest.Dtos.Vehicle;

public class KnapsackService {

   public  int solveOptimized(List<Vehicle> vehicles, int maxHours) {

    int[] dp = new int[maxHours + 1];

    for (Vehicle v : vehicles) {
        for (int w = maxHours; w >= v.getTime(); w--) {
            dp[w] = Math.max(dp[w], v.getImpact() + dp[w - v.getTime()]);
        }
    }

    return dp[maxHours];
}

}