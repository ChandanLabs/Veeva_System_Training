package org.selfpractice.demo.practicestest01;
import java.util.*;

public class StockTrading {

    static void main() {
            Scanner sc = new Scanner(System.in);

            int n = sc.nextInt();
            int[] arr = new int[n];

            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            buySellOneTime(arr);
//            buySellUnlimitedTime(arr);

    }

    // Task- 1 >> One Transaction|| you may buy once and share once print maxium profit and the the day numbers(1-  indexd) if no profit is possible print 0 -1 -1
    static void buySellOneTime(int[] prices) {
        int minPrice = prices[0];
        int buyDay = 0;
        int sellDay = -1;
        int maxProfit = 0;

        for (int i = 1; i < prices.length; i++) {
            int profit = prices[i] - minPrice;

            if (profit > maxProfit) {
                maxProfit = profit;
                sellDay = i;
            }

            if (prices[i] < minPrice) {
                minPrice = prices[i];
                buyDay = i;
            }
        }
        if (maxProfit == 0) {
            System.out.println("0 -1 -1");
        } else {
            System.out.println(maxProfit);
            System.out.println(buyDay);
            System.out.println(sellDay);
        }
    }

    // Task- 2 >> unlimited transaction || you may buy and sell any numbers of times print the maximum total profit
    static void buySellUnlimitedTime(int[] prices) {
        int totalProfit = 0;

        for (int i = 1; i < prices.length; i++) {
            if (prices[i] > prices[i - 1]) {

                //logic to calculate the total profit
//                totalProfit =

            }
        }

        System.out.println(totalProfit);
    }

}
