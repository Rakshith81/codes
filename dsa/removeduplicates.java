public class removeduplicates {
    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 3, 4, 4, 5}; // Example array with duplicates
        int newLength = removeduplicate(arr);
        System.out.println("New length of array without duplicates: " + newLength);
        System.out.print("Array after removing duplicates: ");
        for (int i = 0; i < newLength; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        
    }
    static int removeduplicate(int[] arr){
        int k=0;
        for(int i=1;i<arr.length;i++){
            if(arr[k]!=arr[i]){
                k++;
                arr[k]=arr[i];
            }
        }
        return k++; // Return the new length of the array without duplicates
    }
    
}
