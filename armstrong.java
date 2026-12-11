public class armstrong{
public static void main(String[]args){
    int n=153,copy=n,sum=0;
    while (copy>0){
    int d=copy%10;
    sum+=d*d*d;
    copy/=10;
    }
    System.out.println(n+(sum==n?"is an armstrong number":"is not an armstrong number"));
}
}
  