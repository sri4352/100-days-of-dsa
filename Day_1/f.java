package Day_1;

import java.util.ArrayList;
import java.util.Arrays;

// First and Second Smallest in an array
 public class f {
    public ArrayList<Integer> minAnd2ndMin(int[] arr) {
        ArrayList<Integer> ans =new ArrayList<>();
        int smallest =arr[0];
        int s_smallest =Integer.MAX_VALUE;
        for (int i =1;i<arr.length;i++)
        {
            if (arr[i]<smallest)
            {
                s_smallest =smallest;
                smallest =arr[i];
            } else if (arr[i]<s_smallest && arr[i]!=smallest) {
                s_smallest =arr[i];
            }
        }
        if (s_smallest==Integer.MAX_VALUE)return new ArrayList<>(Arrays.asList(-1));
        return new ArrayList<>(Arrays.asList(smallest,s_smallest));
    }
}
