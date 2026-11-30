class Solution {
    public int[] sortArray(int[] nums) {
        // n -> 10^4
        // merge sort -> nlogn + N extra space
        int n = nums.length;
        dfs(0, n-1, nums);
        return nums;
    }

    public void dfs(int i, int j, int nums[]){
        if(i >= j) return ;
        int mid = i + (j-i)/2;
        // sort the left half and right half
        dfs(i, mid, nums);
        dfs(mid+1, j, nums);
        // now both mids are sorted, merge these 2 arrays
        merge(i, mid, mid+1, j, nums);
    }

    public void merge(int s, int mid,int sj, int e, int nums[]){
        int temp[] = new int[e-s+1];
        int ptr = 0, si = s;
        while(s <= mid && sj <= e){
            int l = nums[s], r = nums[sj];
            if(l <= r){
                temp[ptr++] = nums[s++];
            }
            else{
                temp[ptr++] = nums[sj++];
            }
        }
        while(s <= mid){
            temp[ptr++] = nums[s++];
        }
        while(sj <= e) temp[ptr++] = nums[sj++];

        // now the temp array is ready and sorted
        // copy temp over to nums
        for(int i=0; i<temp.length; i++){
            nums[si+i] = temp[i];
        }
    }
}