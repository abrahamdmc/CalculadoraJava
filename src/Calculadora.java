import java.util.*;
import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingresa una expresión: ");
        String expr = sc.nextLine();

        try {
            List<String> posfijo = infijoAPosfijo(expr);
            double resultado = evaluarPosfijo(posfijo);
            System.out.println("Posfijo: " + posfijo);
            System.out.println("Resultado: " + resultado);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }


    private static List<String> tokenizar(String expr) {
        List<String> tokens = new ArrayList<>();
        StringBuilder num = new StringBuilder();

        for (char c : expr.toCharArray()) {
            if (Character.isDigit(c) || c == '.') {
                num.append(c);
            } else {
                if (num.length() > 0) {
                    tokens.add(num.toString());
                    num.setLength(0);
                }
                if ("-+*/^()".indexOf(c) >= 0) {
                    tokens.add(String.valueOf(c));
                }
            }
        }
        if (num.length() > 0) tokens.add(num.toString());
        return tokens;
    }


    private static final Map<String, Integer> prioridad = Map.of("+", 1, "-", 1, "*", 2, "/", 2, "^", 3);

    public static List<String> infijoAPosfijo(String expr) {
        List<String> tokens = tokenizar(expr);
        List<String> salida = new ArrayList<>();
        Stack<String> pila = new Stack<>();

        for (String token : tokens) {
            if (token.matches("\\d+(\\.\\d+)?")) {
                salida.add(token);
            }
            else if ("+-*/^".contains(token)) {
                while (!pila.isEmpty() && !pila.peek().equals("(") && prioridad.get(pila.peek()) >= prioridad.get(token)) {

                    salida.add(pila.pop());

                }
                pila.push(token);
            }
            else if (token.equals("(")) {
                pila.push(token);
            }
            else if (token.equals(")")) {
                while (!pila.isEmpty() && !pila.peek().equals("(")) {
                    salida.add(pila.pop());
                }
                pila.pop();
            }
        }

        while (!pila.isEmpty()) salida.add(pila.pop());
        return salida;
    }



    public static double evaluarPosfijo(List<String> posfijo) {
        Stack<Double> pila = new Stack<>();

        for (String token : posfijo) {
            if (token.matches("\\d+(\\.\\d+)?")) {
                pila.push(Double.parseDouble(token));
            }
            else {
                double b = pila.pop();
                double a = pila.pop();

                switch (token) {
                    case "+": pila.push(a + b); break;
                    case "-": pila.push(a - b); break;
                    case "*": pila.push(a * b); break;
                    case "/": pila.push(a / b); break;
                    case "^": pila.push(Math.pow(a, b)); break;
                }
            }
        }
        return pila.pop();
    }
}