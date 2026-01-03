import java.util.Arrays;

public class InbuiltSort {
    public static void PrintArr(int arr[]){
        for(int i=0;i<arr.length;i++){    
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

        public static void main(String[] args) {
        int arr[] = {5,4,1,3,2};
        //InsertionSort(arr);
        //Arrays.sort(arr);
        Arrays.sort(arr,0,3);
        PrintArr(arr);
    }
}
