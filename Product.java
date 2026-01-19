import java.util.*;

public class Product {
    String name;
    Product (String name){

        this.name=name;
    }
    public void setName(String name){
        this.name=name;
    }
}

class Shop extends Product{

    Shop(String name) {
        super( name);
    }
    public static void main(String []args){
        Product p1=new Product("Cake");
        Product p2=new Product("choco");
        Map<Product,Integer> mp=new HashMap<>();
        System.out.println(mp.put(p1,Integer.valueOf(2)));
        System.out.println(mp.put(p2,Integer.valueOf(3)));
        System.out.println(mp.put(p1,Integer.valueOf(5)));
        System.out.println(mp.remove(p1));
        System.out.println(mp.remove(p1));
        System.out.println(mp.get(p1));
        System.out.println(mp.containsValue(Integer.valueOf(3)));

    }
}

