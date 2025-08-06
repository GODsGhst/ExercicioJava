import java.util.Scanner;

public class ExercicioJava {
    public static void main(String[] args) {
        
        // Exercício 1: Declaração de variáveis e conversões implícitas
        int numeroInt = 10;
        long numeroLong = numeroInt; // Conversão implícita de int para long
        float numeroFloat = numeroLong; // Conversão implícita de long para float
        double numeroDouble = numeroFloat; // Conversão implícita de float para double
        
        System.out.println("Exercício 1 - Conversões Implícitas:");
        System.out.println("Int: " + numeroInt);
        System.out.println("Long: " + numeroLong);
        System.out.println("Float: " + numeroFloat);
        System.out.println("Double: " + numeroDouble);
        System.out.println();

        
        // Exercício 2: Casting explícito (de double para int)
        double numeroDouble2 = 10.75;
        int numeroInt2 = (int) numeroDouble2; // Casting explícito
        System.out.println("Exercício 2 - Casting Explícito:");
        System.out.println("Número double: " + numeroDouble2);
        System.out.println("Número int (após cast): " + numeroInt2);
        System.out.println();

        
        // Exercício 3: Divisão de inteiros e conversão para double
        Scanner scanner = new Scanner(System.in);
        System.out.print("Exercício 3 - Digite o primeiro número (int): ");
        int num1 = scanner.nextInt();
        
        System.out.print("Exercício 3 - Digite o segundo número (int): ");
        int num2 = scanner.nextInt();
        
        // Realiza a divisão e converte para double
        double resultado = (double) num1 / num2;
        System.out.println("Resultado da divisão como double: " + resultado);
        System.out.println();

        
        // Exercício 4: Código ASCII e conversão de int para char
        System.out.print("Exercício 4 - Digite um caractere: ");
        char caractere = scanner.next().charAt(0);
        
        int codigoASCII = (int) caractere;
        System.out.println("Código ASCII do caractere '" + caractere + "': " + codigoASCII);
        
        // Conversão de número para caractere
        int numero = 65; // Código ASCII de 'A'
        char caractereConvertido = (char) numero;
        System.out.println("Número " + numero + " convertido para caractere: " + caractereConvertido);
        System.out.println();
        
        // Exercício 5: Upcasting e Downcasting
        System.out.println("Exercício 5 - Upcasting e Downcasting:");
        Animal animal = new Cachorro();
        animal.falar(); // Upcasting - método do Cachorro
        
        if (animal instanceof Cachorro) {
            Cachorro cachorro = (Cachorro) animal;  // Downcasting
            cachorro.falar();  // Método específico de Cachorro
        }
        System.out.println();
        
        // Exercício 6: Conversão de array de double para int
        double[] numerosDouble = {1.2, 3.5, 7.8, 9.9};
        int[] numerosInt = new int[numerosDouble.length];
        
        for (int i = 0; i < numerosDouble.length; i++) {
            numerosInt[i] = (int) numerosDouble[i];
        }
        
        System.out.println("Exercício 6 - Conversão de Array:");
        System.out.println("Array de doubles: ");
        for (double n : numerosDouble) {
            System.out.print(n + " ");
        }
        System.out.println();
        
        System.out.println("Array de ints: ");
        for (int n : numerosInt) {
            System.out.print(n + " ");
        }
        System.out.println();
        
        // Exercício 7: Object e casting incorreto
        System.out.println("Exercício 7 - Casting Incorreto:");
        Object obj = "Texto como Object";
        
        try {
            Integer numeroErrado = (Integer) obj; // Tentando cast incorreto
        } catch (ClassCastException e) {
            System.out.println("Erro: " + e);
        }
        
        // Correção do cast
        obj = 42;
        Integer numeroCorreto = (Integer) obj;
        System.out.println("Número após cast correto: " + numeroCorreto);
        System.out.println();

        // Exercício 8: Entrada do usuário e conversão para int, double e char
        scanner.nextLine();  // Limpar o buffer
        System.out.print("Exercício 8 - Digite uma entrada (como String): ");
        String entrada = scanner.nextLine();
        
        try {
            int numeroInt3 = Integer.parseInt(entrada);
            System.out.println("Valor como int: " + numeroInt3);
        } catch (NumberFormatException e) {
            System.out.println("Erro ao converter para int.");
        }
        
        try {
            double numeroDouble3 = Double.parseDouble(entrada);
            System.out.println("Valor como double: " + numeroDouble3);
        } catch (NumberFormatException e) {
            System.out.println("Erro ao converter para double.");
        }
        
        if (entrada.length() == 1) {
            char caractere2 = entrada.charAt(0);
            System.out.println("Valor como char: " + caractere2);
        } else {
            System.out.println("Entrada inválida para char.");
        }
        
        scanner.close();
    }
}

class Animal {
    public void falar() {
        System.out.println("Animal faz um som.");
    }
}

class Cachorro extends Animal {
    @Override
    public void falar() {
        System.out.println("Cachorro: Au Au!");
    }
}

class Gato extends Animal {
    @Override
    public void falar() {
        System.out.println("Gato: Miau!");
    }
}
