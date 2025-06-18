import java.util.*;
import java.math.*;

class Mcd{
  public static int mcd(int m, int n){
    int r=m%n;
    if(r==0){return(n);}
    else{
       return(mcd(n,r));
    }
  }
  public static void main(String[] args){
    Scanner read=new Scanner(System.in);
    int a,b;
    a=read.nextInt();
    b=read.nextInt();

    int mcd=mcd(a,b);
    System.out.println(mcd);

  }
}
