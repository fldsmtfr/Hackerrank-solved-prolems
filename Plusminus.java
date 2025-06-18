import java.math.*;
import java.util.*;
import java.util.Scanner;

class Plusminus{

	public static void main(String[] args){
		Scanner leer=new Scanner(System.in);
		int n=0, positive=0,negative=0,cero=0,number=0;
		n=leer.nextInt();
		for(int i=0;i<n;i++){
		    number=leer.nextInt();
		    if(number<0){
		    //System.out.println("El numero es negativo");
		    negative++;}
		    if(number==0){
		     //System.out.println("El numero es cero");
		     cero++;}
		    if(number>0){positive++;}
		}
		float positiverate=0,cerorate=0,negativerate=0;
		positiverate= (float)positive/n;
		cerorate=(float)cero/n;
		negativerate=(float)negative/n;
		System.out.println(positiverate);
		System.out.println(cerorate);
		System.out.println(negativerate);
	}
}
