package leituraarq;
import java.io.File;
import java.util.Scanner;
import java.io.FileNotFoundException;

public class Leituraarq {
	 public static void main(String[] args) {
	        // Especifique o caminho para o arquivo de texto
		    int qtd=0;
	        String caminhoArquivo = "c:\\temp\\produto.txt";
	        try {
	            // Crie um objeto File para representar o arquivo
	            File arquivo = new File(caminhoArquivo);
	            // Crie um objeto Scanner para ler o conteúdo do arquivo
	            Scanner leitor = new Scanner(arquivo);
	            Scanner leia = new Scanner(System.in);
	            // Use um loop para ler e imprimir cada linha do arquivo
	            while (leitor.hasNextLine()) {
	                String linha = leitor.nextLine();
		            System.out.println(linha);
		            qtd++;
	            }
	            // Feche o Scanner após a leitura do arquivo
	            leitor.close();
	            leia.close();
	            System.out.println(qtd);
	        } catch (FileNotFoundException e) {
	            System.out.println("Arquivo não encontrado: " + caminhoArquivo);
	        }
	    }
}
