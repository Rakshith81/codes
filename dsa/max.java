import java.util.Scanner;

class max{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [] arr= new int[5];
        System.out.println("Enter 5 numbers:");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println(max(arr,1,2));
        sc.close();
    }

    static int max(int[] arr, int start, int end){
        int maxval=arr[start];
        for(int i=start;i<=end;i++){
            if(arr[i]>maxval)
                maxval=arr[i];

        }
        return maxval;
        
    }
}