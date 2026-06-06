package lerarquivo3;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Lerarquivo3 {
		public static void main(String[] args) {
	        // Especifique o caminho para o arquivo de texto
	        String caminhoArquivo = "c://temp//Produto.txt";
	        String codigo;
	        String nome;
	        String preco;
	        String categoria;
	        try {
	            // Crie um objeto File para representar o arquivo
	            File arquivo = new File(caminhoArquivo);
	            // Crie um objeto Scanner para ler o conteúdo do arquivo
	            Scanner leitor = new Scanner(arquivo);
	            Scanner leia = new Scanner(System.in);
	            // Use um loop para ler e imprimir cada linha do arquivo
	            System.out.println("Estou iniciando");
	            while (leitor.hasNextLine()) {
	                String linha = leitor.nextLine();
	                codigo = linha.substring(0,2);
	                nome=linha.substring(3,34);
	                preco=linha.substring(36,40);
	                categoria=linha.substring(46,47);
	                System.out.println(codigo + " - "+ nome + " - "+ preco);
	            }
	            // Feche o Scanner após a leitura do arquivo
	            leitor.close();
	        } catch (FileNotFoundException e) {
	            System.out.println("Arquivo não encontrado: " + caminhoArquivo);
	        }
	    }
}
