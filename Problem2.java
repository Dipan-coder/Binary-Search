class Problem2{
    static int findMinElement(int[] arr){
        int n = arr.length;
        int st = 0, end = n-1, ans = -1;
        while(st <= end){
            int mid = st + (end-st)/2;
            if(arr[mid] > arr[n-1]) st = mid + 1;
            else{ ans = mid;
                end = mid - 1;}
        }
        return ans;
    }

    static int findMaxElement(int[] arr){
        int n = arr.length;
        int st = 0, end = n-1, ans = -1;
        while(st <= end){
            int mid = st + (end-st)/2;
            if(arr[mid] > arr[n-1]){
            ans = mid;
            st = mid + 1;}
            else{ 
                end = mid - 1;
            }
        }
        return ans;
    }

    static int findTarget(int[] arr,int target){
        int n = arr.length;
        int st = 0, end = n-1, ans = -1;
        while(st <= end){
            int mid = st + (end-st)/2;
            if(arr[mid] == target) return mid;
            else{
                if(arr[st] < arr[mid]){ //st to mid sorted
                if(target >= arr[st] && target < arr[mid]) end = mid - 1; //target is in st to mid
                else st = mid + 1;
                }


                else{   //mid to end sorted
                if(target > arr[mid] && target <= arr[end]) st = mid + 1; //target is in mid to end
                else end = mid - 1;
                }
            }
        }
        return ans;
    }

    public static void main(String[] args) {
//Binary search in rotated sorted array

        int[] arr = {4,5,6,7,8,1,2,3};
    //find the index of minimum element in rotated sorted array
        System.out.println("the index of minimum element in the array is: "+findMinElement(arr));

    //find the index of maximum element in rotated sorted array
        System.out.println("the index of maximum element in the array is: "+findMaxElement(arr));

    //find the index of the target value if not return -1
        int target = 3;
        System.out.println("the index of target is: "+findTarget(arr, target));


    }
}