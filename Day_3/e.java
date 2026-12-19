package Day_3;
// single number(leet code 136)
public class e {
    public int singleNumber(int[] nums) {
        int ans =0;
        for (int i:nums)
        {
            ans =ans^i;
        }
        return ans;
    }
}
