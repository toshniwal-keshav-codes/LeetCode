class Solution(object):
    def change(self, amt, coins):
        """
        :type amount: int
        :type coins: List[int]
        :rtype: int
        """
        dp = [0]* (amt+1)
        dp[0] = 1
        for i  in coins:
            for j in range(i, amt+1):
                dp[j]+= dp[j-i]

        return dp[amt]
        