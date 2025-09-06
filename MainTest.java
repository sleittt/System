import org.testng.annotations.Test;
import static org.testng.AssertJUnit.assertEquals;
import static org.testng.Assert.assertThrows;

public class MainTest {

    @Test
    public void testMethod1() {
        assertEquals(20, Main.Method1(4, 5));
        assertEquals(0, Main.Method1(0, 5));
        assertEquals(0, Main.Method1(4, 0));
        assertEquals(100, Main.Method1(10, 10));
        assertEquals(-15, Main.Method1(-3, 5));
        assertEquals(-15, Main.Method1(3, -5));
        assertEquals(15, Main.Method1(-3, -5));
    }

    @Test
    public void testMethod2() {
        assertEquals(20, Main.Method2(4, 5));
        assertEquals(100, Main.Method2(10, 10));
        assertEquals(6, Main.Method2(2, 3));
    }

    @Test
    public void testMethod3() {
        assertEquals(20, Main.Method3(4, 5));
        assertEquals(0, Main.Method3(0, 5));
        assertEquals(0, Main.Method3(4, 0));
        assertEquals(100, Main.Method3(10, 10));
        assertEquals(-15, Main.Method3(-3, 5));
        assertEquals(-15, Main.Method3(3, -5));
        assertEquals(15, Main.Method3(-3, -5));
    }

    @Test
    public void testMethod4() {
        assertEquals(20, Main.Method4(4, 5));
        assertEquals(100, Main.Method4(10, 10));
        assertEquals(6, Main.Method4(2, 3));
    }

    @Test
    public void testMethod5() {
        assertEquals(8, Main.Method5(2, 4));
        assertEquals(16, Main.Method5(2, 8));
        assertEquals(32, Main.Method5(4, 8));
    }

    @Test
    public void testMultiply() {
        assertEquals(20, Main.multiply(4, 5));
        assertEquals(0, Main.multiply(0, 5));
        assertEquals(0, Main.multiply(4, 0));
        assertEquals(100, Main.multiply(10, 10));
        assertEquals(-15, Main.multiply(-3, 5));
        assertEquals(-15, Main.multiply(3, -5));
        assertEquals(15, Main.multiply(-3, -5));
    }

    @Test
    public void testMultiplyOverflow() {
        assertThrows(ArithmeticException.class, () -> Main.multiply(Integer.MAX_VALUE, 2));
    }

    @Test
    public void testMultiplyWithArithmeticProgression() {
        assertEquals(20, Main.multiplyWithArithmeticProgression(4, 5));
        assertEquals(0, Main.multiplyWithArithmeticProgression(0, 5));
        assertEquals(0, Main.multiplyWithArithmeticProgression(4, 0));
        assertEquals(100, Main.multiplyWithArithmeticProgression(10, 10));
        assertEquals(-15, Main.multiplyWithArithmeticProgression(-3, 5));
        assertEquals(-15, Main.multiplyWithArithmeticProgression(3, -5));
        assertEquals(15, Main.multiplyWithArithmeticProgression(-3, -5));
    }

    @Test
    public void testMultiplyWithStreams() {
        assertEquals(20, Main.multiplyWithStreams(4, 5));
        assertEquals(0, Main.multiplyWithStreams(0, 5));
        assertEquals(0, Main.multiplyWithStreams(4, 0));
        assertEquals(100, Main.multiplyWithStreams(10, 10));
        assertEquals(-15, Main.multiplyWithStreams(-3, 5));
        assertEquals(-15, Main.multiplyWithStreams(3, -5));
        assertEquals(15, Main.multiplyWithStreams(-3, -5));
    }

    @Test
    public void testMultiplyWithSquareIdentity() {
        assertEquals(20, Main.multiplyWithSquareIdentity(4, 5));
        assertEquals(0, Main.multiplyWithSquareIdentity(0, 5));
        assertEquals(0, Main.multiplyWithSquareIdentity(4, 0));
        assertEquals(100, Main.multiplyWithSquareIdentity(10, 10));
        assertEquals(-15, Main.multiplyWithSquareIdentity(-3, 5));
        assertEquals(-15, Main.multiplyWithSquareIdentity(3, -5));
        assertEquals(15, Main.multiplyWithSquareIdentity(-3, -5));
    }

    @Test
    public void testMultiplyDivideAndConquer() {
        assertEquals(20, Main.multiplyDivideAndConquer(4, 5));
        assertEquals(0, Main.multiplyDivideAndConquer(0, 5));
        assertEquals(0, Main.multiplyDivideAndConquer(4, 0));
        assertEquals(100, Main.multiplyDivideAndConquer(10, 10));
        assertEquals(-15, Main.multiplyDivideAndConquer(-3, 5));
        assertEquals(-15, Main.multiplyDivideAndConquer(3, -5));
        assertEquals(15, Main.multiplyDivideAndConquer(-3, -5));
    }

    @Test
    public void testMultiplyWithSquareSum() {
        assertEquals(20, Main.multiplyWithSquareSum(4, 5));
        assertEquals(0, Main.multiplyWithSquareSum(0, 5));
        assertEquals(0, Main.multiplyWithSquareSum(4, 0));
        assertEquals(100, Main.multiplyWithSquareSum(10, 10));
        assertEquals(-15, Main.multiplyWithSquareSum(-3, 5));
        assertEquals(-15, Main.multiplyWithSquareSum(3, -5));
        assertEquals(15, Main.multiplyWithSquareSum(-3, -5));
    }

    @Test
    public void testMultiplyWithGeometricProgression() {
        assertEquals(20, Main.multiplyWithGeometricProgression(4, 5));
        assertEquals(0, Main.multiplyWithGeometricProgression(0, 5));
        assertEquals(0, Main.multiplyWithGeometricProgression(4, 0));
        assertEquals(100, Main.multiplyWithGeometricProgression(10, 10));
        assertEquals(-15, Main.multiplyWithGeometricProgression(-3, 5));
        assertEquals(-15, Main.multiplyWithGeometricProgression(3, -5));
        assertEquals(15, Main.multiplyWithGeometricProgression(-3, -5));
    }

    @Test
    public void testMultiplyWithCompletableFuture() {
        assertEquals(20, Main.multiplyWithCompletableFuture(4, 5));
        assertEquals(0, Main.multiplyWithCompletableFuture(0, 5));
        assertEquals(0, Main.multiplyWithCompletableFuture(4, 0));
        assertEquals(100, Main.multiplyWithCompletableFuture(10, 10));
        assertEquals(-15, Main.multiplyWithCompletableFuture(-3, 5));
        assertEquals(-15, Main.multiplyWithCompletableFuture(3, -5));
        assertEquals(15, Main.multiplyWithCompletableFuture(-3, -5));
    }

    @Test
    public void testMultiplyWithReflection() throws Exception {
        assertEquals(20, Main.multiplyWithReflection(4, 5));
        assertEquals(0, Main.multiplyWithReflection(0, 5));
        assertEquals(0, Main.multiplyWithReflection(4, 0));
        assertEquals(100, Main.multiplyWithReflection(10, 10));
        assertEquals(-15, Main.multiplyWithReflection(-3, 5));
        assertEquals(-15, Main.multiplyWithReflection(3, -5));
        assertEquals(15, Main.multiplyWithReflection(-3, -5));
    }

    @Test
    public void testMultiplyWithReflectionOverflow() {
        assertThrows(Exception.class, () -> Main.multiplyWithReflection(Integer.MAX_VALUE, 2));
    }

    @Test
    public void testMultiplyWithJShell() throws Exception {
        assertEquals(20, Main.multiplyWithJShell(4, 5));
        assertEquals(0, Main.multiplyWithJShell(0, 5));
        assertEquals(0, Main.multiplyWithJShell(4, 0));
        assertEquals(100, Main.multiplyWithJShell(10, 10));
        assertEquals(-15, Main.multiplyWithJShell(-3, 5));
        assertEquals(-15, Main.multiplyWithJShell(3, -5));
        assertEquals(15, Main.multiplyWithJShell(-3, -5));
    }

    @Test
    public void testEdgeCases() {
        // Граничные случаи
        assertEquals(0, Main.Method1(0, 0));
        assertEquals(0, Main.Method3(0, 0));
        assertEquals(0, Main.multiply(0, 0));

        // Большие числа
        assertEquals(1000000, Main.Method1(1000, 1000));
        assertEquals(1000000, Main.Method3(1000, 1000));
        assertEquals(1000000, Main.multiply(1000, 1000));
    }

    @Test
    public void testConsistencyBetweenMethods() {
        int a = 7;
        int b = 6;

        int result1 = Main.Method1(a, b);
        int result2 = Main.Method3(a, b);
        int result3 = Main.multiply(a, b);
        int result4 = Main.multiplyWithArithmeticProgression(a, b);
        int result5 = Main.multiplyWithStreams(a, b);

        assertEquals(42, result1);
        assertEquals(42, result2);
        assertEquals(42, result3);
        assertEquals(42, result4);
        assertEquals(42, result5);
    }
}