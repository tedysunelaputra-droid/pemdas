import java.util.Scanner;
import java.lang.Math;

public class Latpemdas {
    public static void main(String[] args) {

        Segitiga obj = new Segitiga(5, 5);
        System.out.println(obj.a);
        System.out.println(obj.t);
        System.out.println(obj.getluas());
        System.out.println(obj.getkeliling());
        System.out.println();

        Persegi p = new Persegi(5);
        System.out.println(p.s);
        System.out.println(p.getluas());
        System.out.println(p.getkeliling());
        System.out.println();

        lingkaran l = new lingkaran(9);
        System.out.println(l.getluas());
        System.out.println(l.getkeliling());
        System.out.println(l.getJarijari());



    }

}

class Segitiga{
    public double a;
    public double t;

    public Segitiga(double alass, double tii){
        this.a=alass;
        this.t=tii;

    }
    public double getluas(){
        return (double)  1/2 * this.a * this.t;
    }
    public double getkeliling(){
        return (double) Math.sqrt((a * a) + (t * t)) + t + a;

    }
    public double getalas(){
        return this.a;

    }
    public double gettinggi(){
        return this.t;
    }

    public void setA(double a) {
        this.a = a;
    }
    public void setT(double t) {
        this.t=t;
    }
}



class Persegi {
    public double s;

    public Persegi(double sisi) {
        this.s = sisi;

    }

    public double getluas() {
        return (double)  this.s * this.s;
    }

    public double getkeliling() {
        return (double) 4* this.s;

    }

    public double getsisisi() {
        return this.s;

    }

    public void sets(double s) {
        this.s = s;
    }

}




class lingkaran {
    public double r;

    public lingkaran(double luas) {
        this.r= luas;

    }

    public double getluas() {
        return (double) this.r * this.r * 3.14;
    }

    public double getkeliling() {
        return (double) this.r * 2 * 3.14;

    }
    public double getJarijari(){
        return this.r;

    }

    public void setr(double R) {
        this.r = R;
    }

}