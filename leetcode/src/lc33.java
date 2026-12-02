public class lc33 {
    public static void main(String[] args) {
        int[] arr = {4,5,6,7,1,2,3};
        int target = 2;
        System.out.print(rotated_arr(arr,target));
    }
    static int rotated_arr(int[] arr, int target){
        int start = 0;
        int end = arr.length-1;

        while(start<=end){
            int mid = start + (end-start)/2;
            // If middle element is target, return its index
            if(arr[mid] == target){
                return mid;
            }
            // CASE 1: Check whether LEFT HALF is sorted
            if(arr[mid]>=arr[start]){ //left half is sorted
                if(target<arr[mid] && target>=arr[start]){  // Target lies between start n mid Therefore, search in left half
                  end = mid-1;
                }else{
                    start = mid+1; // Target is not in left half,Search in right half
                }
            } // CASE 2: Otherwise, RIGHT HALF is sorted
            else{
                if(target>arr[mid] && target<=arr[end]){ // Target lies between mid and high,Therefore, search in right half
                    start = mid+1;
                }else{
                    //target is not in the right half,search left
                    end = mid-1;
                }
            }

        }
        return -1; // Target does not exist
    }
}
