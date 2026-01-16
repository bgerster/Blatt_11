package p1;

public class P1_main {
public static void main(String[] args) {
double a= 6;
int b= 2;


System.out.println(rekursionPotenzieren(a, b));
System.out.println(berechnePotIt(a, b));
}

public static double rekursionPotenzieren (double a, int b) {

if (b == 0) {
    return 1.0;

} 
else {
    return a* rekursionPotenzieren(a, b-1);
}  
}

public static double berechnePotIt (double a , int b) {
    if ( b==0) return 1.0;
    double c = a;
    for (int i = 1; i< b; i++) {
        c *= a;
    }
    return c;
    }
    
}
