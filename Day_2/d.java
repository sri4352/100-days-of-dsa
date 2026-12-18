package Day_2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

// difference of two array(leetcode 2215)
public class d {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        HashSet<Integer> set1 =new HashSet<>();
        HashSet<Integer> set2 =new HashSet<>();
        for (int i:nums1)
        {
            set1.add(i);
        }
        for (int i:nums2)
        {
            set2.add(i);
        }
        List<Integer> ans1 =new ArrayList<>();
        for (int i:set1)
        {
            if (!set2.contains(i))
            {
                ans1.add(i);
            }
        }
        List<Integer> ans2 =new ArrayList<>();
        for (int i:set2)
        {
            if (!set1.contains(i))
            {
                ans2.add(i);
            }
        }
        List<List<Integer>> ans =new ArrayList<>();
        ans.add(ans1);
        ans.add(ans2);
        return ans;
    }
}
