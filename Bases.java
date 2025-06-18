
import java.util.*;
import java.math.*;
import java.util.Scanner;

class Bases{

  public static void main(String[] args){
    Scanner leer=new Scanner(System.in);
    int basef=0,numi=0; //Todos los numeros dados serán base 10
    ArrayList<Integer> residuos=new ArrayList<>();

    //Leemos la base inicial, el numero en esta base y la base deseada
    numi=leer.nextInt();
    basef=leer.nextInt();

    //Ahora generamos los residuos:
    int res=0;
    int div=numi;
    while(div!=0){
      res=div%basef;
      div=(div-res)/basef;
      residuos.add(res);
    }

    //Generamos el string
    String numero="";
    for(int i=residuos.size()-1;i>=0;i--){
      numero=numero+(Integer.toString(residuos.get(i)));
    }
    System.out.println(numero);

  }
}
