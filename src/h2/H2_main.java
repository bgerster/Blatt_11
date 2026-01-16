package h2;
import java.util.Arrays;

public class H2_main {
    static int [] cache = new int [1000];
    public static void main(String[] args) {
        int n = 40;
     Arrays.fill(cache, -1);
     cache [0] = 0;
     cache [1] = 1;

     long start, end;
     start = System.nanoTime();
    int r1 = fibonacci(n);
    end = System.nanoTime();
    System.out.println("Rekursiv: Ergebnis = " + r1 +
                       ", Zeit = " + (end - start) + " ns");

    start = System.nanoTime();
    int r2 = fibonacciCached(n);
    end = System.nanoTime();
    System.out.println("Cached:   Ergebnis = " + r2 +
                       ", Zeit = " + (end - start) + " ns");

    
    start = System.nanoTime();
    int r3 = fibonacciIterativ(n);
    end = System.nanoTime();
    System.out.println("Iterativ: Ergebnis = " + r3 +
                       ", Zeit = " + (end - start) + " ns");


}

public static int fibonacci (int n) {

    if(n ==0) {
        return 0;
    }
    else if (n ==1) {
        return 1;
    }
    else {
        return fibonacci(n-1) + fibonacci(n-2);
    }
}
public static int fibonacciCached(int n) {
    if (cache[n] != -1) {
        return cache[n];   
    }

    cache[n] = fibonacciCached(n - 1) + fibonacciCached(n - 2);
    return cache[n];
}

public static int fibonacciIterativ(int n) {
    if (n == 0) return 0;
    if (n == 1) return 1;

    int a = 0;
    int b = 1;

    for (int i = 2; i <= n; i++) {
        int c = a + b;
        a = b;
        b = c;
    }
    return b;
}

public static void benchmark(int n) {
    long start, end;

    start = System.nanoTime();
    int r1 = fibonacci(n);
    end = System.nanoTime();
    System.out.println("Rekursiv: " + r1 + " Zeit: " + (end - start));

    start = System.nanoTime();
    int r2 = fibonacciCached(n);
    end = System.nanoTime();
    System.out.println("Cached:   " + r2 + " Zeit: " + (end - start));

    start = System.nanoTime();
    int r3 = fibonacciIterativ(n);
    end = System.nanoTime();
    System.out.println("Iterativ: " + r3 + " Zeit: " + (end - start));
}
}
