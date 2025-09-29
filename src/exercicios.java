class Exercicios {
    public static void main(String[] args) {

        System.out.println("a) Números de 100 a 200:");
        for (int i = 100; i <= 200; i++) {
            System.out.print(i + " ");
        }
        System.out.println("\n");

        System.out.println("b) Soma dos números pares de 1 até 1000:");
        int soma = 0;
        for (int i = 2; i <= 1000; i += 2) {
            soma += i;
        }
        System.out.println(soma + "\n");

        System.out.println("c) Múltiplos de 5 entre 1 e 100:");
        for (int i = 5; i <= 100; i += 5) {
            System.out.print(i + " ");
        }
        System.out.println("\n");

        System.out.println("d) Fatoriais de 1 a 6:");
        for (int n = 1; n <= 6; n++) {
            int fatorial = 1;
            for (int j = 1; j <= n; j++) {
                fatorial *= j;
            }
            System.out.println(n + "! = " + fatorial);
        }
        System.out.println();

        System.out.println("e) Série de Fibonacci até passar de 50:");
        int a = 0, b = 1;
        System.out.print(a + " " + b + " ");
        while (true) {
            int c = a + b;
            if (c > 50) break;
            System.out.print(c + " ");
            a = b;
            b = c;
        }
        System.out.println("\n");

        System.out.println("f) Sequência com regra de x (exemplo x = 13):");
        int x = 13;
        while (x != 1) {
            if (x % 2 == 0) {
                x = x / 2;
            } else {
                x = 3 * x + 1;
            }
            System.out.print(x);
            if (x != 1) System.out.print(" -> ");
        }
        System.out.println();
    }
}
