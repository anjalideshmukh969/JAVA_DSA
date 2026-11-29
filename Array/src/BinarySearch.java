////Question: Search for a target element and return its index. If not found, return -1.
//public class BinarySearch {
//    public static void main(String[] args) {
//        int[] arr = {10,20,30,40,50,60,70};
//        int target = 40;
//        System.out.println(search(arr,target));
//
//    }
//    static int search(int[] arr, int target){
//        int start = 0;
//        int end = arr.length-1;
//        while(start<=end){
//            int mid = start+(end-start)/2;
//            if(target<arr[mid]){
//                end = mid -1;
//            }else if(target>arr[mid]){
//                start = mid+1;
//            }else{
//                return mid;
//            }
//        }
//        return -1;
//    }
//}
//Q2 - Order-Agnostic Binary Search
//public class BinarySearch {
//    public static void main(String[] args) {
//        int[] arr = {90, 70, 50, 30, 10};
//        int target = 30;
//        System.out.print(orderArgnostic(arr,target));
//    }
//    static int orderArgnostic(int[] arr, int target){
//        int start = 0;
//        int end = arr.length-1;
//        boolean isAsc = arr[start]<arr[end];
//
//        while(start<=end){
//            int mid = start + (end-start)/2;
//
//            if(arr[mid] == target){
//                return mid;
//            }
//            if(isAsc){
//                if(arr[mid]>target){
//                    end = mid-1;
//                }else{
//                    start = mid+1;
//                }
//            }else{
//                if(arr[mid]>target){
//                    start = mid+1; //move right
//                }else{
//                    end = mid-1;//left
//                }
//            }
//        }
//        return -1;
//    }
//}

//Complexity: O(log n) time, O(1) space.
//Q3 Find the first occurrence of an element
//public class BinarySearch {
//    public static void main(String[] args) {
//        int[] arr = {1,2,2,2,3,4,5,6};
//        int target = 2;
//        System.out.print(firstOccurrence(arr,target));
//
//    }
//    static int firstOccurrence(int[] arr,int target){
//        int start = 0;
//        int end = arr.length-1;
//        int ans = -1;
//
//        while(start<=end){
//            int mid = start + (end-start)/2;
//
//            if(arr[mid] == target){
//                ans = mid;
//                end = mid-1; //We save the match and keep searching left to find an earlier occurrence.
//            }else if(arr[mid] >target){
//                end = mid-1;
//            }else{
//                start = mid+1;
//            }
//
//        }
//       return ans;
//    }
//}
//Q4 - last occurrence
//public class BinarySearch {
//    public static void main(String[] args) {
//       int[] arr = {1,2,2,3,4,4,4,5,5,6};
//       int target = 5;
//       System.out.print(lastOccurrence(arr,target));
//    }
//    static int lastOccurrence(int[]arr,int target){
//        int start = 0;
//        int end = arr.length-1;
//        int ans= -1;
//
//        while(start<=end){
//            int mid = start + (end-start)/2;
//
//            if(arr[mid] == target){
//                ans = mid;
//                start = mid+1;
//            }else if(arr[mid]<target){
//                start = mid+1;
//            }else{
//                end = mid-1;
//            }
//        }
//        return ans;
//    }
//}

//Remember:
//- First occurrence → Search left (end = mid - 1).
//- Last occurrence → Search right (start = mid + 1).
//Time: O(log n) | Space: O(1).


//Q5 Count allOccurrences of a target
//public class BinarySearch {
//    public static void main(String[] args) {
//        int[] arr = {2,4,4,4,4,7,9};
//        int tar = 4;
//
//    }
//    static int allOccurrences(int[] arr,int tar){
//
//    }
//}
//Q6 Search Insert Position (LeetCode 35) - Find the index where the target exists. If it doesn't exist, return the index where it should be inserted to maintain sorted order.
//public class BinarySearch {
//    public static void main(String[] args) {
//        int[] arr = {1,3,5,6,8,11};
//        int target = 4;
//        System.out.print(searchInserting(arr,target ));
//       // We are NOT actually inserting the target into the array. We are only finding the index where it should be inserted.
//    }
//    static int searchInserting(int[] arr,int target){
//        if(arr.length == 0){
//            return 0; // Empty array → insert at index 0
//        }
//        int start = 0;
//        int end = arr.length-1;
//
//        while(start<=end){
//            int mid = start + (end-start)/2;
//
//            if(arr[mid] == target){
//                return mid;
//            }else if(arr[mid]>target){
//                end = mid-1; // Search left half
//            }else{
//                start = mid+1;
//            }
//        }
//        return start; // If not found, start is the correct insertion index
//    }
//}
//Q7 - FIND floor of an element- Floor = greatest elem smaller than or equal to target.
public class BinarySearch {
    public static void main(String[] args) {
        int[] arr = {2,4,4,4,4,7,9};
        int tar = 4;

    }
    static int allOccurrences(int[] arr,int tar){


    }
}