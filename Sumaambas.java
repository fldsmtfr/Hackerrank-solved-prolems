import java.util.*;
import java.math.*;

class Sumaambas{
  public static int sum=0;

  public static int suma(int n){
    if(n==0){return(0);}
    else{
       sum=sum+n;
       n--;
       //System.out.println("La suma va: "+sum);
       return(suma(n));
    }
  }

  public static void main(String[] args){
    Scanner read=new Scanner(System.in);
    int n=read.nextInt();
    int k=n;
    suma(n);
    System.out.println(" De manera recursiva obtenemos: " +sum);
    int sumita=0;
    for(int i=k;i>=0;i--){
      //System.out.print("Tenemos: "+i);
      sumita=sumita+i;
    }
    System.out.println("De manera iterativa obtenemos: " +sumita);
  }
}
