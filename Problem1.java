class Problem1{
    static int findFirstOccureence(int[] arr,int x){
        int idx = -1;
        int st = 0, end = arr.length-1;
        while(st <= end){
            int mid = st + (end - st)/2;
            if(arr[mid] == x){
                idx = mid;
                end = mid - 1;
            }
            else if(x < arr[mid]) end = mid - 1;

            else st = mid + 1;
        }
        return idx;
    }

    static int sqrt(int x){
        int ans = -1;
        int st = 0, end = x;
        while(st <= end){
            int mid = st + (end - st)/2;
            int val = mid*mid;
            if(val == x) return mid;

            else if(val > x) end = mid - 1;
            else{
                st = mid + 1;
                ans = mid;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
    // find the first occurrence of given element x ,given the array is sorted. If no occurrence return -1
        int[] arr = {5,5,5,5,6,6,7,8,9};
        int x = 5;
        System.out.println("first occureence of x: "+findFirstOccureence(arr, x));

    //find the square root of the given +ve value x .Round it off to the nearest int value.
    int y = 26;
        System.out.println("Square root of y is: "+sqrt(y));
    }
}