class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
         if(nums1.length > nums2.length){
            return findMedianSortedArrays(nums2, nums1);
        }

        int n1 = nums1.length;
        int n2 = nums2.length;

        int totallength = n1 + n2;

        int low = 0;
        int high = n1;

        while(low <= high){

            int i = low + (high - low) / 2;           // This on nums1
            int j = (totallength + 1) / 2 - i;        // This on nums2
   
            //Use Ternary Operator.
            int l1 = (i == 0) ? Integer.MIN_VALUE : nums1[i - 1];   
            int r1 = (i == n1) ? Integer.MAX_VALUE : nums1[i];

            int l2 = (j == 0) ? Integer.MIN_VALUE : nums2[j - 1];
            int r2 = (j == n2) ? Integer.MAX_VALUE : nums2[j];

            //Valid Partition
            if(l1 <= r2 && l2 <= r1){

                //If total element or length is even
                if(totallength % 2 == 0){
                    return ((double) Math.max(l1 , l2) + Math.min(r1 , r2)) / 2.0;
                }
                //for odd
                else{
                    return Math.max(l1 , l2);
                }
            }
            //Move binary search left
            else if(l1 > r2){
                high = i - 1;
            }
            //Move binary search right 
            else{
                low = i + 1;
            }
        }

        return 0.0;
    }
}