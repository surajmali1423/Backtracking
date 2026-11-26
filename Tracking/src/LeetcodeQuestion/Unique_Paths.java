package LeetcodeQuestion;

public class Unique_Paths {
    static  int  Maze(int sr , int sc , int er , int ec , int [][] path){

        if(sr > er || sc > ec) return 0;
        if(sr == er && sc == ec) return 1;
        if(path[sr][sc] != 0) return path[sr][sc];


        int downWay = Maze(sr+1 , sc , er, ec  , path);
        int rightWay = Maze(sr , sc+1, er , ec , path);
        path[sr][sc] = downWay + rightWay;
        return path[sr][sc];
    }

    static int Unique(int m , int n){
        int [][] path = new int[m+1][n+1];

        return Maze(1 , 1 , m , n , path);
    }

    public static void main(String[] args) {
        int m = 3;
        int n = 7;

        System.out.println(Unique(m , n));
    }
}
