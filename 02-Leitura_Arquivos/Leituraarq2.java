package leituraarq2;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Leituraarq2 {
	public static void main(String[] args) {
	        // Especifique o caminho para o arquivo de texto
	        String caminhoArquivo = "c:\\temp\\produto.txt";
	        String nome;
	        int qtd = 0;
	        try {
	            // Crie um objeto File para representar o arquivo
	            File arquivo = new File(caminhoArquivo);
	            // Crie um objeto Scanner para ler o conteúdo do arquivo
	            Scanner leitor = new Scanner(arquivo);
	            String letra="3";
	            // Use um loop para ler e imprimir cada linha do arquivo
	            while (leitor.hasNextLine()) {
	                String linha = leitor.nextLine();
	                nome=linha.substring(46,47);
	                if (nome.equals(letra)) {
	                	qtd++;
	                }
	                }
	 	            // Feche o Scanner após a leitura do arquivo
	            leitor.close();
	            System.out.println(qtd);
	          } catch (FileNotFoundException e) {
	            System.out.println("Arquivo não encontrado: " + caminhoArquivo);
	        }
	    }
}
