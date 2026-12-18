class Solution {
    public boolean exist(char[][] board, String word) {
        for(int i=0;i<board.length;i++)
        {
            for(int j=0;j<board[0].length;j++)
            {
                if(find(i,j,board,word,0))
                    return true;
            }
        }
        return false;
    }
    public boolean find(int i,int j,char[][] b,String w,int idx)
    {
        if(idx==w.length())
            return true;
        if(i<0 || j<0 || i==b.length || j==b[0].length || b[i][j]!=w.charAt(idx))
            return false;
        char temp=b[i][j];
        b[i][j]='$';
        boolean ans=find(i-1,j,b,w,idx+1)||find(i+1,j,b,w,idx+1)||find(i,j-1,b,w,idx+1)||find(i,j+1,b,w,idx+1);
        b[i][j]=temp;
        return ans;
    }
}