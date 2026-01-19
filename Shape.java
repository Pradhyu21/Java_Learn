/**
 * @author sreek
 **/
public sealed abstract class Shape permits Triangle,Circle {
    public abstract double getArea();
}
non-sealed class Triangle extends Shape{
    int b,h;
    Triangle(int b,int h){
        this.b=b;
        this.h=h;
    }
    @Override
    public double getArea(){
        return this.b*this.h/2;
    }
    public static void main(String[] args){
        Triangle t=new Triangle(2,3);
        System.out.println(t.getArea());
    }
}
final class Circle extends Shape{
    int r;
    @Override
    public double getArea(){
        return r*r;
    }
}
