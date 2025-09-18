package actividad_en_clase_17_09_2025;

public class Calculadora {

    /**
     * Calcula la raíz cuadrada de un número positivo.
     * Maneja casos especiales: cero y negativos.
     *
     * @param x número a evaluar
     * @return raíz cuadrada de x si es válida
     * @throws IllegalArgumentException si x es negativo
     */
    public double calcularRaiz(double x) throws IllegalArgumentException {
        // Caso especial: cero
        if (x == 0) {
            return 0.0;
        }

        // Caso inválido: número negativo
        if (x < 0) {
            throw new IllegalArgumentException(
                "Error: No se puede calcular la raíz cuadrada de un número negativo (" + x + ")"
            );
        }

        // Caso válido: número positivo (entero o decimal)
        return Math.sqrt(x);
    }

    /**
     * Sobrecarga del método para entradas tipo Object (manejo no numérico)
     *
     * @param entrada objeto a evaluar
     * @return raíz cuadrada de entrada si es numérica y válida
     * @throws IllegalArgumentException si entrada es null o no es numérica
     */
    public double calcularRaiz(Object entrada) {
        if (entrada == null) {
            throw new IllegalArgumentException("Error: Entrada nula, no es un número válido.");
        }

        if (entrada instanceof Number) {
            // Si es un número, convertir a double y delegar al método principal
            return calcularRaiz(((Number) entrada).doubleValue());
        } else {
            // Si no es un número (ej: String, símbolo, etc.)
            throw new IllegalArgumentException("Error: Entrada no numérica (" + entrada + ")");
        }
    }

    // Método main para probar los casos
    public static void main(String[] args) {
        Calculadora calc = new Calculadora();

        // Casos de prueba
        System.out.println("√4 = " + calc.calcularRaiz(4));       // 2 exacto
        System.out.println("√2 = " + calc.calcularRaiz(2));       // 1.41...
        System.out.println("√0.25 = " + calc.calcularRaiz(0.25)); // 0.5
        System.out.println("√0 = " + calc.calcularRaiz(0));       // 0

        try {
            System.out.println("√-4 = " + calc.calcularRaiz(-4)); // ERROR
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {
            System.out.println("√abc = " + calc.calcularRaiz("abc")); // ERROR
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
