package p2;

public class P2_main {
public static void main(String[] args) {
   
    int Log = 16;

    System.out.println(rekursiv(Log));
    System.out.println(iterativ(Log));
}

public static int rekursiv (int Log) {

    if (Log == 1) return 0;
    else {
       return 1 + rekursiv(Log /2 );
    }
}

public static int iterativ (int Log){
    if (Log ==1) {
        return 0;
    } else {
        int i = 1;
        while (Log / 2 != 1) {
            Log /= 2;
            i++;
        }
        return i;
    }
}


}
