
class Solution:
    def subArrayRanges(self, nums):
        n = len(nums)
        sum_max = 0
        sum_min = 0

        stack = []

        # Sum of subarray maximums
        for i in range(n + 1):
            while stack and (i == n or nums[stack[-1]] < nums[i]):
                mid = stack.pop()
                left = stack[-1] if stack else -1

                sum_max += nums[mid] * (mid - left) * (i - mid)

            if i < n:
                stack.append(i)

        stack = []

        # Sum of subarray minimums
        for i in range(n + 1):
            while stack and (i == n or nums[stack[-1]] > nums[i]):
                mid = stack.pop()
                left = stack[-1] if stack else -1

                sum_min += nums[mid] * (mid - left) * (i - mid)

            if i < n:
                stack.append(i)

        return sum_max - sum_min
