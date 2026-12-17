package Day_1;
// move all zeros to the end
public class l {

    void pushZerosToEnd(int[] arr) {
        int i =0;
        int j =0;
        while (j<arr.length)
        {
            if (arr[j]!=0)
            {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                i++;
            }
            j++;
        }
    }
}
