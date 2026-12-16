package Day_1;

import java.util.HashSet;

// leetcode 217(easy)
public class b {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> ans =new HashSet<>();
        for (int i:nums)
        {
            if (ans.contains(i))return true;
            else ans.add(i);
        }
        return false;
    }
}
