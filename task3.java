import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Iterator;
import java.util.Collections;


public class task3 {
public static void main(String[]args){
    Scanner sc= new Scanner(System.in);

    List<Double>price=new ArrayList<>();


    System.out.println("enter no of orders");
    int size=sc.nextInt();

    System.out.println("enter order prices");
    for(int i=0;i<size;i++){
        price.add((double) sc.nextInt());
    }
    Iterator<Double>iterator= price.iterator();
  while(iterator.hasNext()){
      if(iterator.next()<500){
          iterator.remove();
      }
  }

  for(int i=0;i< price.size();i++){
      if(price.get(i)>5000){
          price.set(i,price.get(i)*0.1);
      }

  }
  double Trevenue=0;
  for(double order:price){
      Trevenue+=order;
  }

  Collections.sort(price);

  System.out.println("sorted order"+price);
  System.out.println("total revenoue"+Trevenue);


}
}
