package Graphs;

/*
Given a 2d matrix grid[][] of size n*m, consisting of 'W's (Water) and 'L's (Land). Find the number of islands.

Note: An island is either surrounded by water or the boundary of a grid and is formed by connecting adjacent 
lands horizontally or vertically or diagonally i.e., in all 8 directions.

Input: grid[][] = [['L', 'L', 'W', 'W', 'W'], 
                  ['W', 'L', 'W', 'W', 'L'], 
                  ['L', 'W', 'W', 'L', 'L'], 
                  ['W', 'W', 'W', 'W', 'W'], 
                  ['L', 'W', 'L', 'L', 'W']]
Output: 4
Explanation:
The image below shows all the 4 islands in the grid.

Input: grid[][] = [['W', 'L', 'L', 'L', 'W', 'W', 'W'], 
                    ['W', 'W', 'L', 'L', 'W', 'L', 'W']]
Output: 2
Explanation:
The image below shows 2 islands in the grid.

*/
import java.util.*;
public class numberOfIslands {
    static void solve(int n, int m, boolean[][] v, char[][] grid){

        if(n<0||m<0||n>=grid.length||m>=grid[0].length ||v[n][m]||grid[n][m] == 'W')return;

        v[n][m] = true;

        solve(n-1,m,v,grid);
        solve(n+1,m,v,grid);
        solve(n,m-1,v,grid);
        solve(n,m+1,v,grid);
        
        solve(n-1,m+1,v,grid);
        solve(n+1,m+1,v,grid);
        solve(n+1,m-1,v,grid);
        solve(n-1,m-1,v,grid);
    }

    static int countIslands(char[][] grid){
        int n=grid.length;
        int m = grid[0].length;

        boolean[][] visit = new boolean[n][m];

        int count=0;

        for(boolean row[]:visit)Arrays.fill(row,false);

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j] == 'L' && !visit[i][j]){
                    solve(i,j,visit,grid);
                    count++;
                }
            }
        }
        return count;
    }
    public static void main(String [] args){
        // char[][] grid = {
        //     {'L', 'L', 'W', 'W', 'W'},
        //     {'W', 'L', 'W', 'W', 'L'},
        //     {'L', 'W', 'W', 'L', 'L'},
        //     {'W', 'W', 'W', 'W', 'W'},
        //     {'L', 'W', 'L', 'L', 'W'}
        // };
        char[][] grid = {
            {'W', 'L', 'L', 'L', 'W', 'W', 'W'},
            {'W', 'W', 'L', 'L', 'W', 'L', 'W'}
        };
        System.out.println(countIslands(grid));
    }
}
