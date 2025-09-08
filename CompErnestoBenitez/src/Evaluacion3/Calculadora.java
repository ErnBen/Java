package Evaluacion3;

import java.util.Scanner;

// Excepción personalizada
class NumeroNegativoException extends Exception {
    public NumeroNegativoException(String mensaje) {
        super(mensaje);
    }
}

public class Calculadora {
    // Método para calcular factorial
    public static long factorial(int n) throws NumeroNegativoException {
        if (n < 0) {
            throw new NumeroNegativoException("No se puede calcular el factorial de un número negativo.");
        }
        long resultado = 1;
        for (int i = 1; i <= n; i++) {
            resultado *= i;
        }
        return resultado;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            // Primero se pide la operación
            System.out.print("Operación (+, -, *, /, !): ");
            String operacion = sc.nextLine();

            double num1 = 0, num2 = 0;
            double resultado = 0;

            // Si es factorial, solo pedimos un número
            if (operacion.equals("!")) {
                System.out.print("Ingresa un número entero para factorial: ");
                num1 = Integer.parseInt(sc.nextLine());
                resultado = factorial((int) num1);
                System.out.println("Resultado: " + (long) resultado);

            } else {
                // Para las demás operaciones pedimos dos números
                System.out.print("Ingresa el primer número: ");
                num1 = Double.parseDouble(sc.nextLine());

                System.out.print("Ingresa el segundo número: ");
                num2 = Double.parseDouble(sc.nextLine());

                switch (operacion) {
                    case "+":
                        resultado = num1 + num2;
                        break;
                    case "-":
                        resultado = num1 - num2;
                        break;
                    case "*":
                        resultado = num1 * num2;
                        break;
                    case "/":
                        if (num2 == 0) {
                            throw new ArithmeticException("No se puede dividir entre cero.");
                        }
                        resultado = num1 / num2;
                        break;
                    default:
                        throw new IllegalArgumentException("Operación no válida.");
                }
                System.out.println("Resultado: " + resultado);
            }

        } catch (NumberFormatException e) {
            System.out.println("Error: Debes ingresar un número válido.");
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (NumeroNegativoException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
            System.out.println("Nos vemos papu :v");
        }
    }
}
