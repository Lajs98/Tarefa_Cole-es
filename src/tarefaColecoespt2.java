import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class tarefaColecoespt2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite os pares nome-sexo separados por vírgula:");
        System.out.println("Ex: João-M, Maria-F, Pedro-M");

        String entrada = scanner.nextLine();
        String[] pessoas = entrada.split(",");

        List<String> homens = new ArrayList<>();
        List<String> mulheres = new ArrayList<>();

        for (String pessoa : pessoas) {
            String[] partes = pessoa.trim().split("-");

            if (partes.length == 2) {
                String nome = partes[0].trim();
                String sexo = partes[1].trim().toUpperCase();

                if (sexo.equals("M")) {
                    homens.add(nome);
                } else if (sexo.equals("F")) {
                    mulheres.add(nome);
                } else {
                    System.out.println("Gênero inválido: " + sexo + " para " + nome);
                }
            } else {
                System.out.println("Formato inválido: " + pessoa);
            }
        }

        System.out.println("\n🔹 Homens:");
        for (String h : homens) {
            System.out.println(h);
        }

        System.out.println("\n🔸 Mulheres:");
        for (String m : mulheres) {
            System.out.println(m);
        }
    }
}
