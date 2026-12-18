package Day_2;

import java.util.*;

// intersection of multiple arrays(leetcode 2248)
public class c {
    public List<Integer> intersection(int[][] nums) {
        List<Integer> ans =new ArrayList<>();
        int n =nums.length;
        HashMap<Integer,Integer> freq_store =new HashMap<>();
        for (int i =0;i<n;i++)
        {
            for (int j =0;j<nums[i].length;j++)
            {
                freq_store.put(nums[i][j], freq_store.getOrDefault(nums[i][j],0)+1);
            }
        }
        for (Map.Entry<Integer,Integer>entry:freq_store.entrySet())
        {
            if (entry.getValue()==n)ans.add(entry.getKey());
        }
        Collections.sort(ans);
        return ans;
    }
}
