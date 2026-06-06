package pratica_03;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class MainPratica3 {
    public static void main(String[] args) {
        ArvoreAVL arvore = new ArvoreAVL();
        
        // Caminho da base de dados informado no enunciado (Lembre-se das barras duplas \\ no Java)
        String caminhoArquivo = "H:\\Meu Drive\\Material Didático\\ESUDA_ADS\\2026_1\\Algorítmo e Estrutura de Dados\\Atividades\\Leitura_Arquivo\\Ordenação_Dados\\01-Base_Dados\\Produto.txt";

        System.out.println("Iniciando leitura do arquivo Produto.txt...");

        try (BufferedReader br = new BufferedReader(new FileReader(caminhoArquivo))) {
            String linha;
            int contagem = 0;

            while ((linha = br.readLine()) != null) {
                // Ignora linhas em branco
                if (linha.trim().isEmpty()) continue;

                // Fatiando a linha pelo ponto e vírgula
                String[] dados = linha.split(";");
                
                // Pega a primeira posição (0), que é o código, e transforma em número inteiro
                try {
                    int codigo = Integer.parseInt(dados[0].trim());
                    arvore.inserir(codigo);
                    contagem++;
                } catch (NumberFormatException e) {
                    System.err.println("Erro ao converter o código para número na linha: " + linha);
                }
            }

            System.out.println("Leitura concluída! " + contagem + " produtos inseridos na árvore.");
            
            // Imprime a árvore no formato visual
            arvore.imprimirFormatoArvore();

        } catch (IOException e) {
            System.err.println("Erro de leitura: Não foi possível encontrar o arquivo no caminho especificado.");
            System.err.println("Caminho buscado: " + caminhoArquivo);
        }
    }
}