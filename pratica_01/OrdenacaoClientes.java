package pratica_01;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class OrdenacaoClientes {

    public static void main(String[] args) {
        int tamanho = 91;
        String[] codigos = new String[tamanho];
        String[] nomes = new String[tamanho];
        String[] paises = new String[tamanho];

        String caminhoArquivo = "01-Base_Dados/Clientes.txt";

        carregarDados(caminhoArquivo, codigos, nomes, paises, tamanho);
        
        imprimir(codigos, nomes, paises, tamanho, "ANTES");
        
        ordenarBubbleSort(codigos, nomes, paises, tamanho);
        
        imprimir(codigos, nomes, paises, tamanho, "APÓS");
    }

    private static void carregarDados(String caminho, String[] codigos, String[] nomes, String[] paises, int tamanho) {
        try (BufferedReader br = new BufferedReader(new FileReader(caminho))) {
            String linha;
            int indice = 0;
            while ((linha = br.readLine()) != null && indice < tamanho) {
                if (!linha.trim().isEmpty()) {
                    String[] dados = linha.split(";");
                    if (dados.length == 3) {
                        codigos[indice] = dados[0];
                        nomes[indice] = dados[1];
                        paises[indice] = dados[2];
                        indice++;
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Erro de leitura: " + e.getMessage());
        }
    }

    private static void ordenarBubbleSort(String[] codigos, String[] nomes, String[] paises, int n) {
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (nomes[j] != null && nomes[j + 1] != null && nomes[j].compareToIgnoreCase(nomes[j + 1]) > 0) {
                    trocarElementos(nomes, j);
                    trocarElementos(codigos, j);
                    trocarElementos(paises, j);
                }
            }
        }
    }

    private static void trocarElementos(String[] vetor, int indice) {
        String temporario = vetor[indice];
        vetor[indice] = vetor[indice + 1];
        vetor[indice + 1] = temporario;
    }

    private static void imprimir(String[] codigos, String[] nomes, String[] paises, int n, String etapa) {
        System.out.println("--- Clientes " + etapa + " da ordenação ---");
        for (int i = 0; i < n; i++) {
            if (codigos[i] != null) {
                System.out.println(codigos[i] + " | " + nomes[i] + " | " + paises[i]);
            }
        }
        System.out.println();
    }
}