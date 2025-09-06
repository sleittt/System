import jdk.jshell.JShell;
import jdk.jshell.SnippetEvent;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.CompletableFuture;
import java.util.stream.IntStream;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner in = new Scanner(System.in);
        int a= in.nextInt();
        int b= in.nextInt();
        System.out.println(Method1(a,b));
        System.out.println(Method2(a,b));
        System.out.println(Method3(a,b));
        System.out.println(Method4(a,b));
        if (Math.log10(b)/Math.log10(2)%1==0){
            System.out.println(Method5(a,b));
        }
        System.out.println(multiply(a,b));
        System.out.println(multiplyWithArithmeticProgression(a,b));
        System.out.println(multiplyWithStreams(a,b));
        System.out.println(multiplyWithSquareIdentity(a,b));
        System.out.println(multiplyDivideAndConquer(a,b));
        System.out.println(multiplyWithSquareSum(a,b));
        System.out.println(multiplyWithGeometricProgression(a,b));
        System.out.println(multiplyWithCompletableFuture(a,b));
        System.out.println(multiplyWithReflection(a,b));
        System.out.println(multiplyWithJShell(a,b));
    }

    static int Method1(int a, int b){
        int sum=0;
        for (int i = 0; i < b; i++) {
            sum+=a;
        }
        return sum;
    }
    static int Method2(int a, int b){
        return (int)(a / (1 / (double) b));
    }
    static int Method3(double a, double b) {
        if (a == 0 || b == 0) {
            return 0;
        } else if (b > 0) {
            return (int) (a + Method3(a, b - 1));
        }
        return -Method3(a, -b);
    }
    public static int Method4(int a, int b) {
        return (int) Math.pow(10, (Math.log10(a) + Math.log10(b)));
    }
    public static int Method5(int a,int b){
        double k=Math.log10(b)/Math.log10(2);
        return (a <<(int)k);
    }
    public static int multiply(int a, int b) {
        if (a == 0 || b == 0) {
            return 0;
        }
        boolean isNegative = (a < 0) ^ (b < 0);

        long absA = Math.abs((long) a);
        long absB = Math.abs((long) b);
        long result = 0;

        while (absB > 0) {

            if ((absB & 1) == 1) {
                result += absA;
            }

            absA <<= 1;
            absB >>= 1;
        }

        if (isNegative) {
            result = -result;
        }

        if (result < Integer.MIN_VALUE || result > Integer.MAX_VALUE) {
            throw new ArithmeticException("Integer overflow");
        }
        return (int) result;
    }
    public static int multiplyWithArithmeticProgression(int a, int b) {
        if (a == 0 || b == 0) return 0;

        int n = Math.abs(b);
        int first = Math.abs(a);

        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += first;
        }

        return (a < 0) ^ (b < 0) ? -sum : sum;
    }
    public static int multiplyWithStreams(int a, int b) {
        if (a == 0 || b == 0) return 0;

        int absA = Math.abs(a);
        int absB = Math.abs(b);

        int result = IntStream.generate(() -> absA)
                .limit(absB)
                .sum();

        return (a < 0) ^ (b < 0) ? -result : result;
    }

    public static int multiplyWithSquareIdentity(int a, int b) {
        if (a == 0 || b == 0) return 0;
        int sum = a + b;
        int aSquared = square(a);
        int bSquared = square(b);
        int sumSquared = square(sum);
        // (sumSquared - aSquared - bSquared) / 2
        return (sumSquared - aSquared - bSquared) >> 1;
    }

    private static int square(int n) {
        int absN = Math.abs(n);
        int square = 0;
        for (int i = 0; i < absN; i++) {
            square += absN;
        }
        return square;
    }

    public static int multiplyDivideAndConquer(int a, int b) {
        if (a == 0 || b == 0) return 0;
        if (b == 1) return a;
        if (b == -1) return -a;

        boolean isNegative = (a < 0) ^ (b < 0);
        int absA = Math.abs(a);
        int absB = Math.abs(b);

        int half = multiplyDivideAndConquer(absA, absB / 2);
        int result;
        if (absB % 2 == 0) {
            result = half + half;
        } else {
            result = absA + half + half;
        }

        return isNegative ? -result : result;
    }
    public static int multiplyWithSquareSum(int a, int b) {
        int sum = a + b;
        int aSquared = square2(a);
        int bSquared = square2(b);
        int sumSquared = square2(sum);

        return (sumSquared - aSquared - bSquared) / 2;
    }

    private static int square2(int n) {
        int absN = Math.abs(n);
        int result = 0;
        for (int i = 0; i < absN; i++) {
            result += absN;
        }
        return n < 0 ? result : result;
    }
    public static int multiplyWithGeometricProgression(int a, int b) {
        if (a == 0 || b == 0) return 0;

        int absA = Math.abs(a);
        int absB = Math.abs(b);
        int result = 0;
        int counter = 0;

        while (counter < absB) {
            result += absA;
            counter++;
        }

        return (a < 0) ^ (b < 0) ? -result : result;
    }

    public static int multiplyWithCompletableFuture(int a, int b) {
        if (a == 0 || b == 0) return 0;

        int absA = Math.abs(a);
        int absB = Math.abs(b);

        CompletableFuture<Integer>[] futures = new CompletableFuture[absB];

        for (int i = 0; i < absB; i++) {
            futures[i] = CompletableFuture.supplyAsync(() -> absA);
        }

        int result = CompletableFuture.allOf(futures)
                .thenApply(v -> Arrays.stream(futures)
                        .mapToInt(CompletableFuture::join)
                        .sum())
                .join();

        return (a < 0) ^ (b < 0) ? -result : result;
    }

    public static int multiplyWithReflection(int a, int b) throws Exception {
        Method multiplyMethod = Math.class.getDeclaredMethod("multiplyExact", int.class, int.class);
        multiplyMethod.setAccessible(true);

        return (int) multiplyMethod.invoke(null, a, b);
    }

    public static int multiplyWithJShell(int a, int b) throws Exception {
        JShell shell = JShell.create();

        List<SnippetEvent> events = shell.eval(a + " * " + b);

        if (!events.isEmpty() && events.get(0).value() != null) {
            return Integer.parseInt(events.get(0).value());
        }

        throw new ArithmeticException("Multiplication failed");
    }

}
