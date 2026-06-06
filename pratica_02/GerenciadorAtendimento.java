package pratica_02;

import java.util.ArrayList;
import java.util.Scanner;

public class GerenciadorAtendimento {

    // O Scanner é criado aqui fora para que todos os métodos possam usá-lo
    public static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Criando as duas listas dinâmicas baseadas no arquivo do professor
        ArrayList<String> filaComum = new ArrayList<>();
        ArrayList<String> filaPreferencial = new ArrayList<>();
        
        boolean sistemaAtivo = true;

        while (sistemaAtivo) {
            exibirMenu();
            System.out.print("=> ");
            int opcao;

            try {
                opcao = scanner.nextInt();
                scanner.nextLine(); // Limpa o "enter" do teclado para não dar erro na próxima leitura
            } catch (java.util.InputMismatchException ex) {
                System.out.println("\n[ERRO] Entrada inválida. Digite um número entre 1 e 5.");
                scanner.nextLine(); // Limpa o valor inválido
                continue;
            }

            switch (opcao) {
                case 1:
                    adicionarPessoa(filaComum, "Comum");
                    break;
                case 2:
                    adicionarPessoa(filaPreferencial, "Preferencial");
                    break;
                case 3:
                    chamarProximo(filaComum, filaPreferencial);
                    break;
                case 4:
                    exibirFilas(filaComum, filaPreferencial);
                    break;
                case 5:
                    System.out.println("\nEncerrando o sistema. Até logo!");
                    sistemaAtivo = false;
                    break;
                default:
                    System.out.println("\n[ERRO] Por favor, digite uma opção válida.");
                    break;
            }
        }
    }

    private static void exibirMenu() {
        System.out.println("\n==================================");
        System.out.println("   SISTEMA DE ATENDIMENTO ESCOLAR");
        System.out.println("==================================");
        System.out.println("1 - Adicionar na Fila Comum");
        System.out.println("2 - Adicionar na Fila Preferencial");
        System.out.println("3 - Chamar Próximo");
        System.out.println("4 - Exibir Filas Atuais");
        System.out.println("5 - Sair");
    }

    private static void adicionarPessoa(ArrayList<String> fila, String tipo) {
        String nome;

        do {
            System.out.print("\nDigite o nome para a fila " + tipo + ": ");
            nome = scanner.nextLine().trim();

            if (nome.isEmpty()) {
                System.out.println("[ERRO] Nome inválido. Por favor, digite um nome não vazio.");
            } else if (!nome.matches("[A-Za-zÀ-ú ]+")) {
                System.out.println("[ERRO] Nome inválido. Use apenas letras e espaços.");
                nome = "";
            }
        } while (nome.isEmpty());

        fila.add(nome);
        System.out.println(">>> " + nome + " adicionado(a) à fila " + tipo + " com sucesso!");
    }

    private static void chamarProximo(ArrayList<String> filaComum, ArrayList<String> filaPreferencial) {
        System.out.println("\n--- CHAMANDO PRÓXIMO ---");
        
        // A regra de negócio: Preferencial sempre tem prioridade
        if (!filaPreferencial.isEmpty()) {
            // O método remove(0) tira o primeiro da fila e já devolve o nome dele
            String proximo = filaPreferencial.remove(0); 
            System.out.println("Preferencial: " + proximo + ", dirija-se ao guichê!");
        } else if (!filaComum.isEmpty()) {
            String proximo = filaComum.remove(0);
            System.out.println("Comum: " + proximo + ", dirija-se ao guichê!");
        } else {
            System.out.println("Ninguém na fila! Todos foram atendidos.");
        }
    }

    private static void exibirFilas(ArrayList<String> filaComum, ArrayList<String> filaPreferencial) {
        System.out.println("\n--- STATUS DAS FILAS ---");
        
        System.out.println("Preferencial (" + filaPreferencial.size() + " pessoas):");
        for (int i = 0; i < filaPreferencial.size(); i++) {
            System.out.println("  " + (i + 1) + "º - " + filaPreferencial.get(i));
        }

        System.out.println("\nComum (" + filaComum.size() + " pessoas):");
        for (int i = 0; i < filaComum.size(); i++) {
            System.out.println("  " + (i + 1) + "º - " + filaComum.get(i));
        }
    }
}