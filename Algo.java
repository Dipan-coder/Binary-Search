class Algo{
    static boolean BinarySearch(int[] arr,int target){
        int st = 0,end = arr.length - 1;
        while(st<=end){
        int mid = st + (end-st)/2;
            if(arr[mid] == target) return true;

            else if(target < arr[mid]){
                end = mid-1;
            }
            else{
                st = mid+1;
            }
        }
        return false;
    }
    static boolean BinarySearchByRec(int[] arr,int st,int end,int target){
        if(st > end) return false;
        int mid = st + (end - st)/2;
        if(target == arr[mid]) return true;

        else if(target < arr[mid]) return BinarySearchByRec(arr, st, mid-1, target);

        else  return BinarySearchByRec(arr, mid+1, end, target);
    }
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        int target = 5;
        System.out.printf("%d is present in array: %b\n",target,BinarySearch(arr, target));
        System.out.printf("%d is present in array by rec: %b\n",target,BinarySearchByRec(arr, 0, arr.length-1, target));
    }
}