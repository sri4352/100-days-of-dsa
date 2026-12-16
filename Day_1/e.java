package Day_1;

import java.util.Arrays;

// 2nd largest element in  an array
public class e {
    // brute force
//    public int getSecondLargest(int[] arr)
//     {
//         Arrays.sort(arr);
//         int n =arr.length;
//         int largest =arr[n-1];
//         for (int i=n-2;i>=0;i--)
//         {
//             if (arr[i]!=largest)return arr[i];
//         }
//         return -1;
//     }

     // better
//     public int getSecondLargest(int[] arr)
//     {
//         int n =arr.length;
//         int largest =arr[0];
//         int s_largest =Integer.MIN_VALUE;
//         for (int i =1;i<n;i++)
//         {
//             if (arr[i]>largest)largest=arr[i];
//         }
//         for (int i =0;i<n;i++)
//         {
//             if (arr[i]>s_largest && arr[i]<largest)
//             {
//                 s_largest =arr[i];
//             }
//         }
//         return s_largest;
//     }

    // optimize
    public int getSecondLargest(int[] arr) {
        int n =arr.length;
        int largest =arr[0];
        int s_largest =-1;
        for (int i =1;i<n;i++)
        {
            if (arr[i]>largest)
            {
                s_largest =largest;
                largest=arr[i];
            }
           else if (arr[i]>s_largest && arr[i] !=largest)
            {
                s_largest =arr[i];
            }
        }
        return s_largest;
    }

}

