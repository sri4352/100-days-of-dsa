package Day_1;
// check if array is sorted or not
public class g {
    public boolean isSorted(int[] arr) {
        int n = arr.length;
        for (int i =0;i<n-1;i++)
        {
            if (arr[i]<=arr[i+1])continue;
            else return false;
        }
        return true;
    }
}
