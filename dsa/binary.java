public class binary {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5,8,9,12,14}; // Example sorted array
        int target = 13; // Example target value
        int result = binarysearch(arr, target);
        System.out.println(result); // Output the index of the target or where it would be inserted
        
    }
    static int binarysearch(int[] arr,int target){
        int start=0;
        int end=arr.length-1;
        while(start<=end){
            int mid=start+(end-start)/2;
            if(arr[mid]==target)
                return mid;
            else if(arr[mid]<target)
                start=mid+1;
            else
                end=mid-1;
        }
        return end; 
    }
}
