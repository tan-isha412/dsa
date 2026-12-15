class Solution {
    public long maxScore(int[] nums1, int[] nums2, int k) {
        int[][] pair=new int[nums2.length][2];
        for(int i=0;i<nums2.length;i++)
        {
            pair[i][0]=nums1[i];
            pair[i][1]=nums2[i];
        }
        long sum=0,maxS=0;
        Arrays.sort(pair,(a,b)->b[1]-a[1]);
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        for(int[] p:pair)
        {
            pq.offer(p[0]);
            sum+=p[0];
            if(pq.size()>k)
                sum-=pq.poll();
            if(pq.size()==k)
                maxS=Math.max(maxS,sum*p[1]);
        }
        return maxS;
    }
}