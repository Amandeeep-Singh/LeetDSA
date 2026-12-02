class Solution {
    public int dayOfYear(String date) {
        int[] count=new int[]{31,59,90,120,151,181,212,243,273,304,334,365};
        int y=Integer.parseInt(date.substring(0,4));
        int f=0;
        if(leapYear(y))f=1;
        int m=Integer.parseInt(date.substring(5,7));
        int d=Integer.parseInt(date.substring(8,10));
        int s=0;
        if(m>1)s+=count[m-2];
        if(m>2)s+=f;
        s+=d;
        return s;
    }
    boolean leapYear(int y){
        if(y%400==0 || (y%4==0 && y%100!=0)){
            return true;
        }
        return false;
    }
}