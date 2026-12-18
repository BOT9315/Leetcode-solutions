
class Solution:
    def finalPrices(self, prices):
        ans = prices[:]

        for i in range(len(prices)):
            for j in range(i + 1, len(prices)):
                if prices[j] <= prices[i]:
                    ans[i] = prices[i] - prices[j]
                    break

        return ans
