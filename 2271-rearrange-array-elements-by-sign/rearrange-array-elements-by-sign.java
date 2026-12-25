class Solution {
    public int[] rearrangeArray(int[] nums) {
        int arr1[]=new int[nums.length/2];
        int arr2[]=new int[nums.length/2];
        int arr3[]=new int[nums.length];
        int j=0;
        int k=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]>0){
                arr1[j]=nums[i];
                j++;
            }
            else{
                arr2[k]=nums[i];
                k++;
            }
        }

        j=0;
        k=0;

        for(int i=0;i<nums.length;i+=2){
            arr3[i]=arr1[j];
            arr3[i+1]=arr2[k];
            j++;
            k++;
        }
        return arr3;
    }
}