package actividad_en_clase_17_09_2025;

public class Actividad_en_clase_17_09_2025 {

    public static void main(String[] args) {
        Calculadora calc = new Calculadora();

        try {

            System.out.println("√4 = " + calc.calcularRaiz(4));
            System.out.println("√2 = " + calc.calcularRaiz(2));
            System.out.println("√0.25 = " + calc.calcularRaiz(0.25));
            System.out.println("√0 = " + calc.calcularRaiz(0));

            System.out.println("√(-4) = " + calc.calcularRaiz(-4));
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }

        try {
            System.out.println("√('abc') = " + calc.calcularRaiz("abc"));
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }

        try {
            System.out.println("√(null) = " + calc.calcularRaiz(null));
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }
}
