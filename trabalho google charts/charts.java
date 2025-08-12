import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;
import java.util.Scanner;

public class charts {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        // Entrada do usuário
        System.out.print("Informe a quantidade de números: ");
        int quantidade = scanner.nextInt();

        System.out.print("Informe o valor mínimo: ");
        int min = scanner.nextInt();

        System.out.print("Informe o valor máximo: ");
        int max = scanner.nextInt();

        // Validação
        if (min >= max) {
            System.out.println("Erro: valor mínimo deve ser menor que o valor máximo.");
            scanner.close();
            return;
        }

        if (quantidade <= 0) {
            System.out.println("Erro: a quantidade deve ser maior que zero.");
            scanner.close();
            return;
        }

        scanner.close(); // Fecha somente após todas as validações

        int[] numeros = new int[quantidade];

        // Geração dos números aleatórios
        for (int i = 0; i < quantidade; i++) {
            numeros[i] = random.nextInt((max - min) + 1) + min;
        }

        // Geração do HTML com Google Charts
        String nomeArquivo = "grafico.html";

        try (FileWriter writer = new FileWriter(nomeArquivo)) {
            writer.write("<html>\n");
            writer.write("<head>\n");
            writer.write("  <script type=\"text/javascript\" src=\"https://www.gstatic.com/charts/loader.js\"></script>\n");
            writer.write("  <script type=\"text/javascript\">\n");
            writer.write("    google.charts.load('current', {'packages':['corechart']});\n");
            writer.write("    google.charts.setOnLoadCallback(drawChart);\n");

            writer.write("    function drawChart() {\n");
            writer.write("      var data = google.visualization.arrayToDataTable([\n");
            writer.write("        ['Índice', 'Valor'],\n");

            for (int i = 0; i < quantidade; i++) {
                writer.write("        [" + (i + 1) + ", " + numeros[i] + "]");
                if (i < quantidade - 1) {
                    writer.write(",");
                }
                writer.write("\n");
            }

            writer.write("      ]);\n");

            writer.write("      var options = {\n");
            writer.write("        title: 'Amostra Aleatória - Gráfico de Linha',\n");
            writer.write("        curveType: 'function',\n");
            writer.write("        legend: { position: 'bottom' }\n");
            writer.write("      };\n");

            writer.write("      var chart = new google.visualization.LineChart(document.getElementById('curve_chart'));\n");
            writer.write("      chart.draw(data, options);\n");
            writer.write("    }\n");

            writer.write("  </script>\n");
            writer.write("</head>\n");
            writer.write("<body>\n");
            writer.write("  <div id=\"curve_chart\" style=\"width: 900px; height: 500px\"></div>\n");
            writer.write("</body>\n");
            writer.write("</html>\n");

            System.out.println("Arquivo '" + nomeArquivo + "' criado com sucesso!");

        } catch (IOException e) {
            System.out.println("Erro ao escrever o arquivo: " + e.getMessage());
        }
    }
}


