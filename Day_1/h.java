package Day_1;

import java.util.ArrayList;

// remove duplicates from sorted array
public class h {
    // leetcode
    public int removeDuplicates(int[] nums) {
        int i =0;
        int j =1;
        while (j<nums.length)
        {
            if (nums[i]!=nums[j]) {
                i++;
                nums[i] =nums[j];
            }
            j++;
        }
        return i+1;
    }
    // GFG
    ArrayList<Integer> removeDuplicate(int[] nums) {
        ArrayList<Integer> ans =new ArrayList<>();
       ans.add(nums[0]);
       int j =1;
       while (j<nums.length)
       {
           if (ans.get(ans.size()-1)!=nums[j])
           {
               ans.add(nums[j]);
           }
           j++;
       }
       return ans;
    }
}

