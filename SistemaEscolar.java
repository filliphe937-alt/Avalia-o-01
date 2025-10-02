import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] notas = new double[8];  // 8 notas anuais

        // Receber as 8 notas do aluno
        System.out.println("Digite as 8 notas anuais do aluno:");
        for (int i = 0; i < 8; i++) {
            System.out.printf("Nota %d: ", i + 1);
            notas[i] = sc.nextDouble();

            // Validar nota (opcional)
            while (notas[i] < 0 || notas[i] > 10) {
                System.out.println("Nota inválida! Digite uma nota entre 0 e 10.");
                System.out.printf("Nota %d: ", i + 1);
                notas[i] = sc.nextDouble();
            }
        }

        // Média bimestral: as próprias notas (podemos apenas exibir)
        System.out.println("\nMédias Bimestrais:");
        for (int i = 0; i < 8; i++) {
            System.out.printf("Bimestre %d: %.2f\n", i + 1, notas[i]);
        }

        // Média semestral - primeiro semestre (notas 0 a 3)
        double somaSemestre1 = 0;
        for (int i = 0; i < 4; i++) {
            somaSemestre1 += notas[i];
        }
        double mediaSemestre1 = somaSemestre1 / 4;

        // Média semestral - segundo semestre (notas 4 a 7)
        double somaSemestre2 = 0;
        for (int i = 4; i < 8; i++) {
            somaSemestre2 += notas[i];
        }
        double mediaSemestre2 = somaSemestre2 / 4;

        System.out.printf("\nMédia do 1º semestre: %.2f\n", mediaSemestre1);
        System.out.printf("Média do 2º semestre: %.2f\n", mediaSemestre2);

        // Média final (média das médias semestrais)
        double mediaFinal = (mediaSemestre1 + mediaSemestre2) / 2;
        System.out.printf("\nMédia final anual: %.2f\n", mediaFinal);

        sc.close();
    }
}
