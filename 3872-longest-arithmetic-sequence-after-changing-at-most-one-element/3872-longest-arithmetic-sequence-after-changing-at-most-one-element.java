class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length, i = 0, j = 0;
        int curr = nums[j], next = nums[j + 1], diff = next - curr;
        int count = 0;
        int newStart = -1;
        boolean flag = true;

        while(j < n - 1) {
            next = nums[j + 1];

            if(next - curr != diff) {
                if(!flag) {
                    flag = true;
                    count = Math.max(count, j - i + 1);
                    i = newStart;
                    j = newStart;
                    curr = nums[j];
                    diff = nums[j + 1] - curr;
                } else {
                    flag = false;
                    curr = diff + curr;
                    newStart = j;
                    j++;
                }
            } else {
                curr = next;
                j++;
            }
        }
        
        if(flag) {
            if(j - i + 1 == n) return n;
            else count = Math.max(j - i + 2, count);
        } else {
            count = Math.max(j - i + 1, count);
        }

        i = n - 1;
        j = n - 1;
        curr = nums[i];
        next = nums[j - 1];
        diff = next - curr;
        newStart = -1;
        flag = true;

        while(j >= 1) {
            next = nums[j - 1];

            if(next - curr != diff) {
                if(!flag) {
                    flag = true;
                    count = Math.max(count, i - j + 1);
                    i = newStart;
                    j = newStart;
                    curr = nums[j];
                    diff = nums[j - 1] - curr;
                } else {
                    flag = false;
                    curr = diff + curr;
                    newStart = j;
                    j--;
                }
            } else {
                curr = next;
                j--;
            }
        }
        
        if(flag) {
            if(i - j + 1 == n) return n;
            else count = Math.max(i - j + 2, count);
        } else {
            count = Math.max(i - j + 1, count);
        }

        return count;
    }
}