package Day_1;

import java.util.ArrayList;

// intersection of two sorted array(GFG practice)
public class o {
    static ArrayList<Integer> intersection(int arr1[], int arr2[]) {
        int i =0;
        int j =0;
        ArrayList<Integer> ans =new ArrayList<>();
        while (i<arr1.length && j<arr2.length)
        {
            if (arr1[i]==arr2[j])
            {
                if (ans.isEmpty() || ans.get(ans.size()-1)!=arr1[i])
                {
                    ans.add(arr1[i]);
                }
                i++;
                j++;
            } else if (arr1[i]<arr2[j]) {
                i++;
            }
            else j++;
        }
        return ans;
    }
}
