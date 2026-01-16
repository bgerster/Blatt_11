package p3;

public class P3_main {
public static void main(String[] args) {
    int Anlage= 1004;
    int n = 1;

    System.out.println(Zinsenrekursiv(Anlage, n));

}

public static int Zinsenrekursiv (int Anlage, int n) {
    if (n ==0) return Anlage;
    else {
      return Zinsenrekursiv((int) (Anlage * 1.05), n -1);


    }
}
}
