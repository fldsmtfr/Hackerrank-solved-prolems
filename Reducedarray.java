import java.util.*;
import java.math.*;

class Reducedarray{

  public static LinkedHashSet<Character> letras=new LinkedHashSet<>();

  //Función que arma el hasset del string
  public static int hashmaking(String str){
    for(int i=0;i<str.length();i++){
      letras.add(str.charAt(i));
    }
    return(0);
  }

  //Función que cuenta cuantas de cada letra hay
  public static String counting(String str){
    int[] contadores=new int[letras.size()];
    int aux=0;
    String resultado="";
    for(char letter:letras){
      for(int i=0;i<str.length();i++){
        if(letter==str.charAt(i)){contadores[aux]++;}
      }
      aux++;
    }

    ArrayList<Character> wtf=new ArrayList<>(letras);
    for(int i=0;i<letras.size();i++){
      if(contadores[i]%2==1){
        resultado=resultado+Character.toString(wtf.get(i));
      }

    }
   return(resultado);
  }

  public static void main(String[] args){
    Scanner read=new Scanner(System.in);
    String str=read.nextLine();

    hashmaking(str);
    System.out.println(counting(str));
  }



}
