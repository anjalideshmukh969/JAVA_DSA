////Question: Search for a target element and return its index. If not found, return -1.
//public class BinarySearch {
//    public static void main(String[] args) {
//        int[] arr = {10,20,30,40,50,60,70};
//        int target = 40;
//        System.out.println(search(arr,target));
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
//        System.out.print(orderAgnostic(arr,target));
//    }
//    static int orderAgnostic(int[] arr, int target){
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
//        int target = 3;
//        System.out.println( "First Occurrence: " + firstOccurrence (arr,target));
//        System.out.println( "last Occurrence: " + lastOccurrence (arr,target));
//    }
//    static int firstOccurrence(int[] arr,int target){
//
//        int start = 0;
//        int end = arr.length-1;
//        int ans = -1;
//
//        while(start<=end){
//            int mid = start+(end-start)/2;
//
//            if(arr[mid]==target){
//                ans = mid;
//                end = mid-1;
//            }else if(arr[mid]<target){
//                start = mid+1;
//            }else{
//                end = mid-1;
//            }
//        }
//        return ans;
//    }
//
//
//    static int lastOccurrence(int[] arr, int target){
//        int start = 0;
//        int end = arr.length-1;
//        int ans = -1;
//        while(start<=end){
//            int mid = start+(end-start)/2;
//
//            if(arr[mid]==target){
//                ans = mid;
//                start = mid +1;
//            }else if(arr[mid]<target){
//                start = mid+1;
//            }else{
//                end = mid-1;
//            }
//        }
//        return ans;
//
//    }
//}
//Q6 Search Insert Position (LeetCode 35) - Find the index where the target exists. If it doesn't exist, return the index where it should be inserted to maintain sorted order.
//public class BinarySearch {
//    public static void main(String[] args) {
//        int[] arr = {1,3,5,6,8,11};
//        int target = 4;
//        System.out.print(searchInserting(arr,target ));
// // We are NOT actually inserting the target into the array. We are only finding the index where it should be inserted.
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
//Q7 - Ceiling: find the index of The smallest element that is greater than or equal to the target.
//public class BinarySearch {
//    public static void main(String[] args) {
//        int[] arr = {1,2,3,5,8,9};
//        int tar = 4;
//        System.out.print(ceiling(arr,tar));
//
//    }
//    //approach-If arr[mid] >= target, we have found a possible ceiling. Store it in ans and search on the left for a smaller valid value.
//    //If arr[mid] < target, search on the right.
//
//    static int ceiling(int[] arr,int tar){
//        int start = 0;
//        int end = arr.length-1;
//        int ans = -1;
//
//        while(start<=end){
//            int mid = start +(end-start)/2;
//
//            if(arr[mid] >=tar){ //>= already handles both cases: == and >
//                ans = mid; //ans = mid stores the index, IF WE WANT TO FIND ceiling of target elem then ans=arr[mid]..it will give no.
//                end = mid-1;  //Because the current element is a valid ceiling, but we want to find a smaller valid element. So we search on the left
//            }else {
//                start = mid+1;
//            }
//        }
//        return ans;
//    }
//}
//Q8 - FLOOR(Find the index of the greatest element that is smaller than or equal to (<=) the target.)- The greatest element which is smaller or equal to target element
//public class BinarySearch {
//    public static void main(String[] args) {
//        int[] arr = {1,3,5,7,8,11};
//        int target = 12;
//        System.out.print(floor(arr,target));
//    }
//  //approach-If arr[mid] <= target, we have found a possible floor. Store it in ans and search on the right for a bigger valid value.If arr[mid] > target, search on the left.
//  //If arr[mid] > target, search on the left.
//    static int floor(int[] arr,int target ) {
//        int start = 0;
//        int end = arr.length-1;
//        int ans = -1;
//
//        while(start<=end){
//            int mid = start + (end-start)/2;
//
//            if(arr[mid] <= target){
//                ans = mid; //ans = mid stores the index, IF WE WANT TO FIND floor of target elem then ans=arr[mid]..it will give no.
//                start = mid+1;
//            }else{
//                end= mid-1;
//
//            }
//
//        }
//        return ans;
//    }
//}
// Q9-lC(744) smallest letter greater than the target...same as ceiling just the condition will change from <= to < bcz here we've to find greater elm only
//public class BinarySearch {
//    public static void main(String[] args) {
//        char[] letters = {'c', 'f', 'j'};
//        char target = 'f';
//        System.out.print(smallerLetter(letters,target));
//    }
//    static char smallerLetter(char[] letters , char target){
//        int start = 0;
//        int end = letters.length-1;
//        int ans = 0;
//
//        while(start<=end){
//            int mid = start +(end-start)/2;
//
//            if(letters[mid] >target){
//                ans = mid;
//                end = mid-1;
//            }else{
//                start = mid +1;
//            }
//        }
//        return letters[ans];
//    }
//}
//Q10 gfg lower bound - The lower bound of a number is  the smallest index where the element is greater than or equal to the given number.
//If all the elements in the given array are smaller than the target, the lower bound will be the length of the array.
//public class BinarySearch {
//    public static void main(String[] args) {
//        int[] arr = {2, 3, 7, 10, 11, 11, 25};
//        int target = 9;System.out.println(lowerBound(arr,target));
//    }
//    static int lowerBound(int[] arr, int target) {
//
//        int start = 0;
//        int end = arr.length-1;
//        int ans = arr.length;
//
//        while(start<=end){
//            int mid = start + (end-start)/2;
//
//            if(arr[mid] >= target){
//                ans = mid;
//                end = mid-1;
//            }else{
//                start = mid+1;
//            }
//        }
//        return ans;
//    }
//}
//Q11 upper bound - he smallest index  where the element is greater than the  target.
//public class BinarySearch {
//    public static void main(String[] args) {
//        int[] arr = {2, 3, 7, 10, 11, 11, 25};
//        int target = 11;
//        System.out.println(upperBound(arr,target));
//    }
//    static int upperBound(int[] arr, int target) {
//
//        int start = 0;
//        int end = arr.length-1;
//        int ans = arr.length;
//
//        while(start<=end){
//            int mid = start + (end-start)/2;
//
//            if(arr[mid] > target){
//                ans = mid;
//                end = mid-1;
//            }else{
//                start = mid+1;
//            }
//        }
//        return ans;
//    }
//}
//Q12 -  find a position of an element in sorted arr of infinite numbers
//    Exponential Search (also called Range Doubling or Galloping Search) + Binary Search.
//public class BinarySearch {
//    public static void main(String[] args) {
//        int[] arr = {2, 3, 5, 7, 9, 12, 15, 18, 21, 25,26,27,29,31};
//        int target = 18;
//        System.out.print(searchRange(arr,target));
//    }
//    static int searchRange(int[] arr, int target){
//        int start = 0;
//        int end = 1;
//        // Find the search range
//        while(target>arr[end]){
//
//            int newStart = end+1; //new start
//            end = end + (end-start +1)*2; //change the end,double the size of search range
//            start = newStart;
//        }
//        return binarySearch( arr, target,start , end);
//    }
//    static int binarySearch(int[] arr, int target, int start , int end){
//        //binary search
//        while(start<=end){
//            int mid = start + (end-start)/2;
//
//            if(arr[mid] == target){
//                return mid;
//            }else if(arr[mid] > target){
//                end = mid-1;
//            }else{
//                start = mid+1;
//            }
//        }
//        return -1;
//    }
//}
//Q13- Peak index in a Mountain Array - mountain means increasing and then decreasing..middle elem is target
//public class BinarySearch {
//    public static void main(String[] args) {
//        int [] arr = {1,2,3,4,9,8,7,6};
//        System.out.print(findPeakElement(arr));
//
//    }
//    public static int findPeakElement(int[] arr) {
//        int start = 0;
//        int end = arr.length-1;
//
//        while(start<end){ //using < instead of <=  ,Because when low == high, we have reached one remaining index. That index is our peak, so the loop stops.
//            int mid = start + (end-start)/2;
//
//            if(arr[mid] > arr[mid+1]){ //we are in desc slope.
//                end = mid;
//            }else{
//                start = mid+1;
//
//            }
//        }
//        return start; //// When start == end, we have found a peak index
//    }
//}
//Q14 -//search in rotate ar-lc33 see
//Q15-