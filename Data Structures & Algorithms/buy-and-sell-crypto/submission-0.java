class Solution {
        public int maxProfit(int[] prices) {
                int minPrice = prices[0];
                        int best = 0;

                                for (int i = 1; i < prices.length; i++) {
                                            best = Math.max(best, prices[i] - minPrice);
                                                        minPrice = Math.min(minPrice, prices[i]);
                                                                }

                                                                        return best;
                                                                            }
                                                                            }
