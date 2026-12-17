package Day_1;
// left rotation by k (GFG practice)
public class j {
    // approach 1
    public void left_rotate_by_1(int [] arr)
    {
        int temp =arr[0];
        for (int i =0;i<arr.length-1;i++)
        {
            arr[i]=arr[i+1];
        }
        arr[arr.length-1] =temp;
    }
    public void rotateArr(int arr[], int d) {
        if (arr.length == 0) return;
        d =d%arr.length;
        for (int i =1;i<=d;i++)
        {
            left_rotate_by_1(arr);
        }
    }
    // approach 2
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
    public void rotateArr2(int arr[], int d) {
        if (arr.length == 0) return;
        d =d%arr.length;
        reverse(arr,0,d-1);
        reverse(arr,d,arr.length-1);
        reverse(arr,0,arr.length-1);
    }


}
