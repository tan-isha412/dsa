class Solution {
    public void solveSudoku(char[][] board) {
        backtrack(0,0,board);
        return ;
    }
    public boolean backtrack(int r,int c,char[][] b)
    {
        if(r==9)
            return true;
        if(b[r][c]!='.')
        {
            if(c<8)
            {
                if(backtrack(r,c+1,b))
                    return true;
            }
            else
            {
                if(backtrack(r+1,0,b))
                    return true;
            }
        }
        else
        {
            for(int i=1;i<=9;i++)
            {
                if(isSafe(r,c,i,b))
                {
                    b[r][c]=(char)(i+'0');
                    if(c<8)
                    {
                        if(backtrack(r,c+1,b))
                            return true;
                    }
                    else
                    {
                        if(backtrack(r+1,0,b))
                            return true;
                    }
                    b[r][c]='.';
                }
            }
        }
        return false;
    }
    public boolean isSafe(int r,int c,int num,char[][] b)
    {
        for(int i=0;i<9;i++)
        {
            if(b[r][i]==(char)(num+'0')) return false;
        }
        for(int i=0;i<9;i++)
        {
            if(b[i][c]==(char)(num+'0')) return false;
        }
        int startr=(r/3)*3;
        int startc=(c/3)*3;
        for(int i=startr;i<startr+3;i++)
        {
            for(int j=startc;j<startc+3;j++)
            {
                if(i!=r && j!=c && b[i][j]==(char)(num+'0')) return false;
            }
        }
        return true;
    }
}