import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class RomanoParaInt {

    public static int AlgarismoRomanoParaInteiro(String s) {
        Map<Character, Integer> mapaRomanos = new HashMap<>();
        mapaRomanos.put('I', 1);
        mapaRomanos.put('V', 5);
        mapaRomanos.put('X', 10);
        mapaRomanos.put('L', 50);
        mapaRomanos.put('C', 100);
        mapaRomanos.put('D', 500);
        mapaRomanos.put('M', 1000);

        int total = 0;
        int valorAnterior = 0;

        for (int i = s.length() - 1; i >= 0; i--) {
            char simboloAtual = s.charAt(i);
            int valorAtual = mapaRomanos.getOrDefault(simboloAtual, 0);

            if (valorAtual < valorAnterior) {
                total -= valorAtual;
            } else {
                total += valorAtual;
            }

            valorAnterior = valorAtual;
        }

        return total;
    }

    public static void main(String[] args) {
        if (args.length > 0) {
            String algarismos = String.join("", args);
            int valor = AlgarismoRomanoParaInteiro(algarismos.toUpperCase());
            System.out.println(valor);
            return;
        }

        Scanner sc = new Scanner(System.in);
        System.out.print("Informe o algarismo: ");
        String algarismos = sc.nextLine();
        int valor = AlgarismoRomanoParaInteiro(algarismos.toUpperCase());
        System.out.println(valor);

        sc.close();
    }
}
