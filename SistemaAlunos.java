import java.util.Scanner;

public class SistemaAlunos {

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.println("--- SISTEMA DE CADASTRO ACADÊMICO ---");

        // Entrada de dados
        System.out.print("Digite o nome do aluno: ");
        String nome = leitor.nextLine();

        System.out.print("Digite a nota 1: ");
        double nota1 = leitor.nextDouble();

        System.out.print("Digite a nota 2: ");
        double nota2 = leitor.nextDouble();

        // Lógica de processamento
        double media = (nota1 + nota2) / 2;

        System.out.println("\n--- RESULTADO FINAL ---");
        System.out.println("Aluno: " + nome);
        System.out.printf("Média: %.2f%n", media);

        // Estrutura Condicional
        if (media >= 7.0) {
            System.out.println("Status: APROVADO! 🚀");
        } else if (media >= 5.0) {
            System.out.println("Status: EM RECUPERAÇÃO. 📚");
        } else {
            System.out.println("Status: REPROVADO. ❌");
        }

        leitor.close();
    }
}
