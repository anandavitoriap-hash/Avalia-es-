import java.util.Scanner;

public class SistemaEscolar {
   public SistemaEscolar() {
   }

   public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);
      double[] notasAnuais = new double[8];
      System.out.println("--- Sistema de Cálculo de Médias Escolares ---");
      System.out.println("Por favor, insira as 8 notas anuais:");

      for(int i = 0; i < 8; ++i) {
         System.out.printf("Digite a nota anual #%d (entre 0 e 10): ", i + 1);

         while(true) {
            while(!scanner.hasNextDouble()) {
               System.out.println("Entrada inválida! Digite um número.");
               scanner.next();
            }

            double nota = scanner.nextDouble();
            if (nota >= 0.0 && nota <= 10.0) {
               notasAnuais[i] = nota;
               break;
            }

            System.out.println("Nota inválida! Digite um valor entre 0 e 10.");
         }
      }

      double mediaBimestre1 = (notasAnuais[0] + notasAnuais[1]) / 2.0;
      double mediaBimestre2 = (notasAnuais[2] + notasAnuais[3]) / 2.0;
      double mediaBimestre3 = (notasAnuais[4] + notasAnuais[5]) / 2.0;
      double mediaBimestre4 = (notasAnuais[6] + notasAnuais[7]) / 2.0;
      double mediaSemestre1 = (mediaBimestre1 + mediaBimestre2) / 2.0;
      double mediaSemestre2 = (mediaBimestre3 + mediaBimestre4) / 2.0;
      double somaTotal = 0.0;
      double[] var21 = notasAnuais;
      int var20 = notasAnuais.length;

      double mediaFinal;
      for(int var19 = 0; var19 < var20; ++var19) {
         mediaFinal = var21[var19];
         somaTotal += mediaFinal;
      }

      mediaFinal = somaTotal / 8.0;
      System.out.println("\n-------------------------------------------");
      System.out.println("          Relatório de Médias Anuais       ");
      System.out.println("-------------------------------------------");
      System.out.println("\n** Médias Bimestrais **");
      System.out.printf("  Média do 1º Bimestre (Notas 1 e 2):  %.2f\n", mediaBimestre1);
      System.out.printf("  Média do 2º Bimestre (Notas 3 e 4):  %.2f\n", mediaBimestre2);
      System.out.printf("  Média do 3º Bimestre (Notas 5 e 6):  %.2f\n", mediaBimestre3);
      System.out.printf("  Média do 4º Bimestre (Notas 7 e 8):  %.2f\n", mediaBimestre4);
      System.out.println("\n** Médias Semestrais **");
      System.out.printf("  Média do 1º Semestre:                %.2f\n", mediaSemestre1);
      System.out.printf("  Média do 2º Semestre:                %.2f\n", mediaSemestre2);
      System.out.println("\n-------------------------------------------");
      System.out.printf("  MÉDIA FINAL (Média de todas as 8 notas):  %.2f\n", mediaFinal);
      System.out.println("-------------------------------------------");
      scanner.close();
   }
}