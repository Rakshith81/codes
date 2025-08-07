import java.util.ArrayList;

public class find {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4,4, 5}; // Example array
        int target = 4; // Example target value
        int result = searchindex(arr, target, 0);
        System.out.println(result);
        searchall(arr,target,0);
        System.out.println(list);
        
    } 
    static boolean search(int[] arr,int target,int index){
        if(index==arr.length){
            return false;
        }
        return arr[index]==target || search(arr,target,index+1);
    }
    static int searchindex(int[] arr,int target,int index){
        if(index==arr.length){
            return -1;
        }
        if(arr[index]==target)
            return index;
        else
            return  searchindex(arr,target,index+1);
    }
    static ArrayList<Integer> list= new ArrayList<>();
    static void searchall(int[] arr,int target,int index){
        if(index==arr.length){
            return;
        }
        if(arr[index]==target)
            list.add(index);
        searchall(arr, target, index+1);    
    }
       
}
