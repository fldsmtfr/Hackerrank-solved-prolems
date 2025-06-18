import java.util.*;
import java.math.*;

class Repeatedstring{

  public static void main(String[] args){
    Scanner read=new Scanner(System.in);
    String cadena="";
    cadena=read.nextLine();

    int flag=0;
    String first="";
    for(int i=0;i<cadena.length()-1;i++){
      //System.out.println(i + Character.toString(cadena.charAt(i)));
      if(Integer.valueOf(cadena.charAt(i))!=Integer.valueOf(cadena.charAt(i+1)) && Integer.valueOf(cadena.charAt(i+1))!=Integer.valueOf(cadena.charAt(i+2))){
         //System.out.print(i+" "+Integer.valueOf(cadena.charAt(i))+" "+Integer.valueOf(cadena.charAt(i+1))+" "+Integer.valueOf(cadena.charAt(i+2)));
         first=Character.toString(cadena.charAt(i+1));
         break;
      }
      else{
        first="None";
      }
    }
    System.out.println("El primer caracter que no de repite es: "+first);
  }


}
