package Day_1;
// largest element in a array
public class d {
    public static int largest(int[] arr) {
       int largest =arr[0];
       for (int i =1;i<arr.length;i++)
       {
           if (arr[i]>largest)largest=arr[i];
       }
       return largest;
    }
}
