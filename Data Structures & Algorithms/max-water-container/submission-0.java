class Solution {
    public int maxArea(int[] heights) {
        
        // whta im thinkig is just to take max and second max and then calculate thwith by subratctuing their indices and height by min of both and then multiply to get area..is it correct or whre it lack?
// it will not cover all possible solution but only few cases so check all the cases
    int l =0 ;
    int r = heights.length-1 ;
    int maxarea=0;
    while(l<r){
        int width = r-l;
       int height= Math.min(heights[l], heights[r]);
        int area = width*height;
        maxarea= Math.max(maxarea,area);
        if(heights[l]< heights[r]){
            l++;
        } else {
            r --;
        }
    }
    return maxarea;
    }
}
