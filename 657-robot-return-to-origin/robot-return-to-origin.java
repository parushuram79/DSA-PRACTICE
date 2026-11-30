class Solution {
    public boolean judgeCircle(String moves) {
        // int sum=0;
        // for(char c:moves.toCharArray()){
        //     if(c=='U'){
        //         sum++;
        //     }else if(c=='D'){
        //         sum--;
        //     }else if(c=='L'){
        //         sum+=2;
        //     }else{
        //         sum-=2;
        //     }
        // }
        // return sum==0?true:false;
        if(moves.length()%2!=0) return false;
        int y=0;
        int x=0;
        for(char c:moves.toCharArray()){
            if(c=='U'){
                y++;
            }else if(c=='D'){
                y--;
            }else if(c=='L'){
                x++;
            }else{
                x--;
            }
        }
        return x==0&&y==0;
    }
}