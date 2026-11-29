public class lc35 {
    public static void main(String[] args) {
        int[] arr = {1,3,5,6,8,11};
        int target = 4;
        System.out.print(searchInserting(arr,target ));
       // We are NOT actually inserting the target into the array. We are only finding the index where it should be inserted.
    }
    static int searchInserting(int[] arr,int target){
        if(arr.length == 0){
            return 0; // Empty array → insert at index 0
        }
        int start = 0;
        int end = arr.length-1;

        while(start<=end){
            int mid = start + (end-start)/2;

            if(arr[mid] == target){
                return mid;
            }else if(arr[mid]>target){
                end = mid-1; // Search left half
            }else{
                start = mid+1;
            }
        }
        return start; // If not found, start is the correct insertion index
    }
}
