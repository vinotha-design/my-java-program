public class primecheck{
public static void main(String[]args){
    int n=29;
    Boolean prime=n>1;
    for(int i=2;i*i<=n;i++){
       if(n%i==0){
       prime=false;
       break; 
       }
     }
     System.out.println(n+(prime?"is prime":"is not prime"));
}
}