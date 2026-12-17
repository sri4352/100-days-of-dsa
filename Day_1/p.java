package Day_1;

import java.util.HashSet;

// intersection of two arrays(leetcode 349)
public class p {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer>check =new HashSet<>();
        for (int i:nums1)
        {
            check.add(i);
        }
        HashSet<Integer>match =new HashSet<>();
        for (int i:nums2)
        {
            if (check.contains(i))
            {
                match.add(i);
            }
        }
        int n = match.size();
        int [] ans =new int[n];
        int idx =0;
        for (int i:match)
        {
            ans[idx] =i;
            idx++;
        }
        return ans;
    }
}
