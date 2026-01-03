public class Insertion {
    public static void InsertionSort(int arr[]) {
        for(int turn=1;turn<arr.length;turn++){
            int curr = arr[turn];
            int prev = turn-1;
            // Finding out the current position to insert
            while (prev>=0 && arr[prev] > curr) {  // For Decending order Use arr[prev]<curr
                arr[prev+1] = arr[prev];
                prev--;
            }
            // Insertion
            arr[prev+1] = curr;
        }
    }
    public static void PrintArr(int arr[]){
        for(int i=0;i<arr.length;i++){    
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int arr[] = {5,4,1,3,2};
        InsertionSort(arr);
        PrintArr(arr);
    }
}
