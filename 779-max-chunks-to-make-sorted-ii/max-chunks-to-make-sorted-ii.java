class Solution {
    public int maxChunksToSorted(int[] arr) {
        if(arr.length==1) return 1;
        int n=arr.length;
        int[] rmin=new int[arr.length];
        rmin[arr.length-1]=Integer.MAX_VALUE;
        for(int i=n-2;i>=0;i--)
            rmin[i]=Math.min(rmin[i+1],arr[i+1]);
        int maxm=arr[0];
        int cnt=0;
        for(int i=1;i<arr.length;i++)
        {
            if(arr[i]>=maxm)
            {
                if(rmin[i]>=maxm)
                    cnt++;
                maxm=arr[i];
            }
        }
        return cnt+1;
    }
}