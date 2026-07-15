import java.util.Scanner;
class binarydiv{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        long dividend = Math.abs(sc.nextLong());
        long divisor = Math.abs(sc.nextLong());
        long l=0;
        long h=(long)dividend;
        double ans=0;
        while(l<=h){
            long mid=(l+h)/2;
            if(mid*divisor==dividend){
                ans=mid;
                break;
            }
            else if(mid*divisor<dividend){
                ans=mid;
                l=mid+1;
            }
            else{
                h=mid-1;
            }
        }
        System.out.printf(ans);
    }
}