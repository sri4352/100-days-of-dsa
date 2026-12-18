package Day_3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

// intersection of two arrays (leetcode 350)
public class b {
    public int[] intersect(int[] nums1, int[] nums2) {
        ArrayList<Integer> ans =new ArrayList<>();
        HashMap<Integer,Integer> map =new HashMap<>();
        for (int i:nums1)
        {
            map.put(i,map.getOrDefault(i,0)+1);
        }
        for (int i:nums2)
        {
            if (map.containsKey(i))
            {
                if (map.get(i)>0)
                {
                    ans.add(i);
                    map.put(i, map.get(i)-1);
                }
            }
        }
        int[] arr = new int[ans.size()];

        for (int i = 0; i < ans.size(); i++) {
            arr[i] = ans.get(i);
        }
        return arr;
    }
}
