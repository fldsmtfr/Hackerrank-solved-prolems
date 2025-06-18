import java.util.*;
import java.math.*;

class Basesrec{
  public static ArrayList<Integer> array=new ArrayList<>();

  public static int cambio(int num,int base){
    if(num==0){return(0);}
    else{
      int residuo=num%base;
      array.add(residuo);
      num=(num-residuo)/base;
      return(cambio(num,base));
    }
  }

  public static void main(String[] args){
    Scanner leer=new Scanner(System.in);
    //Aquí leemos el número y la base
    int num=leer.nextInt();
    int base=leer.nextInt();

    //iniciamos la función:
    cambio(num,base);

    //Generamos el string
    String numero="";
    for(int i=array.size()-1;i>=0;i--){
      numero=numero+(Integer.toString(array.get(i)));
    }

    //Ahora solo lo imprimimos
    System.out.println(numero);
  }

}
