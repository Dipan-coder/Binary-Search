class Problem3{
    static int findPeak(int[] arr){
        int st = 0, end = arr.length-1;
        while(st <= end){
            int mid = end + (st-end)/2;
            if(arr[mid-1] < arr[mid] && arr[mid+1] < arr[mid]) return mid;

            else if(arr[mid-1] < arr[mid]) st = mid + 1;

            else end = mid - 1;
        }
        return -1;
    }
    static int findKthMissing(int[] arr, int k){
        int st = 0, end = arr.length-1, ans = arr.length;
        while(st <= end){
            int mid = st + (end-st)/2;
            if((arr[mid] - mid - 1) >= k){
                ans = mid;
                end = mid - 1;
            }
            else{
                st = mid + 1;
            }
        }
        return ans + k;
    }
    public static void main(String[] args) {
    //Find peak index in mountain array
        int[] arr = {2,4,6,8,10,8,5};
        System.out.println("The peak of the mountain array is: "+findPeak(arr));

    //Find Kth missing +ve intiger a sorted array
        int[] arr1 = {2,3,4,7,11,12};
        int k = 5;
        System.out.println("Kth missing +ve integer: "+findKthMissing(arr1, k));
    }
}