package t2;

public class T2_main {
    static int d=0;
public static void main(String[] args){
    int a = 100, b= 5, c= 5;

    if( a == b){
     d= d+1;
    }
    if( a == b|| a==c){
     d= d+1;
    }
    if( (a+b)>=c){
     d= d+1;
    }
    if( (a*b*c)>=100){
     d= d+1;
    }
    System.out.println("Der Wert von d ist " + d);
}

}