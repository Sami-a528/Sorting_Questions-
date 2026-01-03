public class CountingSort {
    public static void CountArray(int arr[]) {
        int largest = Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            largest = Math.max(largest, arr[i]);
        }
        int Count[] = new int[largest+1];
        for(int i=0;i<arr.length;i++){
            Count[arr[i]]++;
        }
        // Sorting
        int j=0;
        for(int i=0;i<Count.length;i++){//For decending= for(int i=Count.lenght-1;i>=0;i--)
            while (Count[i]>0) {
                arr[j] = i;
                j++;
                Count[i]--;
            }
        }
    }
    public static void PrintArray(int arr[]) {
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int arr[] = {1,4,1,3,2,4,3,7};
        CountArray(arr);
        PrintArray(arr);
    }
}
