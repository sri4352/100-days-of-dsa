package Day_2;
// missing no in an array(leetcode 268 and GFG practice)
public class a {
    // GFG solution
    int missingNum(int arr[])
    {
        int xor1 =0;
        int xor =0;
        for (int i =0;i<arr.length;i++)
        {
            xor1 =xor1^arr[i];
            xor =xor^(i+1);
        }
        xor =xor^(arr.length+1);
        return xor1^xor;
    }
    // leetcode solution
    public int missingNumber(int[] nums) {
        int xor1 =0;
        int xor =0;
        for (int i =0;i<nums.length;i++)
        {
            xor1 =xor1^nums[i];
            xor =xor^(i+1);
        }
        return xor^xor1;
    }
}

