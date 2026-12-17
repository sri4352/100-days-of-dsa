package Day_1;
// right rotation by k (leetcode 189)
public class k {
    public void reverse(int [] arr,int i,int j)
    {
        while (i<j)
        {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }
    public void rotate(int[] nums, int k) {
        if (nums.length==0)return;
        k =k%nums.length;
        int n =nums.length;
        reverse(nums,0,n-(k+1));
        reverse(nums,n-k,n-1);
        reverse(nums,0,n-1);
    }
}
