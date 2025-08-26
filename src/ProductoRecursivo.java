public class ProductoRecursivo {

    public static int multiplicar(int a, int b) {
        if (b == 0) {
            return 0;
        }
        if (b > 0) {
            return a + multiplicar(a, b - 1);
        }
        return -multiplicar(a, -b);
    }

    public static void main(String[] args) {
        int num1 = 5;
        int num2 = -3;
        int resultado = multiplicar(num1, num2);
        System.out.println(num1 + " x " + num2 + " = " + resultado);
    }
}
