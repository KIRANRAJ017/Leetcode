class Solution {
    static int row,col;
    public int[][] findFarmland(int[][] land) {
        List<List<Integer>> res = new ArrayList<>();
        int r=land.length,c=land[0].length;
        row=-1;
        col=-1;
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                if(land[i][j]==1){
                    dfs(land,i,j,r,c);
                    List<Integer> l = new ArrayList<>();
                    l.add(i);l.add(j);l.add(row);l.add(col);
                    res.add(l);
                    row=-1;
                    col=-1;
                }
            }
        }
        int a[][] = new int[res.size()][4];
        for(int i=0;i<res.size();i++){
            for(int j=0;j<4;j++){
                a[i][j]=res.get(i).get(j);
            }
        }
        return a;
    }
    static void dfs(int land[][],int i,int j,int r,int c){
        if(i>=r || j>=c || land[i][j]==0){
            return;
        }
        row=Math.max(row,i);
        col=Math.max(col,j);
        land[i][j]=0;
        dfs(land,i,j+1,r,c);
        dfs(land,i+1,j,r,c);
    }
}