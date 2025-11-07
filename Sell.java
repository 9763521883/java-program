public class Sell{
    public static int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE;
        int maxProfit1 = 0;
        for (int price : prices) {
            if (price < minPrice) {
                minPrice = price;
            } else if (price - minPrice > maxProfit1) {
                maxProfit1 = price - minPrice;
            }
        }
        return maxProfit1;
    }
    public static void main(String[] args) {
        int[] prices = {2,4,7,5,2};

        System.out.println("Maximum profit should be :"+maxProfit1);
        maxProfit(prices);
        
    }
}
