package Day_1;
//right  rotate by 1 place(clockwise)
public class i {
    // approach 1
    public void rotate(int[] arr) {
        int n =arr.length;
        int temp =arr[n-1];
        int temp2 =arr[0];
        for(int i =1;i<n;i++)
        {
            int temp3 =arr[i];
            arr[i] =temp2;
            temp2 =temp3;
        }
        arr[0] =temp;
    }
    // approach 2
    public void rotate2(int[] arr) {
        int n =arr.length;
        int temp =arr[arr.length-1];
        for (int i =arr.length-1;i>0;i--)
        {
            arr[i] =arr[i-1];
        }
        arr[0] =temp;
    }
    // approach 3
    public void rotate3(int[] arr) {
        int n =arr.length;
        int i =0;
        int j =n-1;
        while (i!=j)
        {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
        }
    }
    // approach 4
    public void rotate4(int[] arr) {
        int n = arr.length;

        reverse(arr, 0, n - 1);
        reverse(arr, 1, n - 1);
    }
    public void reverse(int[] arr, int i, int j) {
        while (i < j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;

            i++;
            j--;
        }
    }

}
