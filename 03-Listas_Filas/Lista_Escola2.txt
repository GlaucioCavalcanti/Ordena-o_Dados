package escola;


	import java.util.ArrayList;
	import java.util.Scanner;

	public class Escola {

		public static Scanner scanner = new Scanner(System.in);
		public static void main(String[] args) {
			ArrayList<String> listPacCom = new ArrayList<>();
			ArrayList<String> listPacPre = new ArrayList<>();
			boolean active = false;
			while (!active) {
				menu();
				int choice = 0;
				int comum=0;
				System.out.print("=> ");
				choice = scanner.nextInt();
				scanner.nextLine();
				
				switch(choice) {
					case 1: 
						if (comum == 1) {
							addComum(listPacCom);
						}
						else {
							addPrefe(listPacPre);							
						}
						break;
					case 2: nextAluno(listAluno); break;
					case 3: exibirFila(listAluno); break;
					case 4: exibirFila(listAluno); break;
					case 5:
						System.out.print("VOCÊ SAIU DO SISTEMA! VOLTE SEMPRE :)");
						active = true;
					break;
						
					default:
						System.out.println("POR FAVOR DIGITE UM VALOR VALIDO");
						System.out.println("");
					break;
				}
			}
		}
		
		public static void menu() {
			
			System.out.println("------ SISTEMA PARA CONSULTÓRIO ------");
			System.out.println("[1] - inserir Paciente");
			System.out.println("[2] - Próximo Paciente");
			System.out.println("[3] - Exibir Fila Comum");
			System.out.println("[4] - Exibir Fila Preferêncial");
			System.out.println("[5] - Sair");

		}
		
		public static void addComumm(ArrayList<String> paciente) {
			String name;
			System.out.println("---- ADICIONAR UM PACIENTE ----");
			System.out.print("Digite o nome do paciente => ");
			name = scanner.nextLine();
			paciente.add(name);
			System.out.println("O PAciente [ " + name + " ] foi adicionado com sucesso");
			System.out.println("");
		}
		
		public static void addPrefe(ArrayList<String> paciente) {
			String name;
			System.out.println("---- ADICIONAR UM PACIENTE ----");
			System.out.print("Digite o nome do paciente => ");
			name = scanner.nextLine();
			paciente.add(name);
			System.out.println("O Paciente [ " + name + " ] foi adicionado com sucesso");
			System.out.println("");
		}
		
		public static void nextAluno(ArrayList<String> aluno) {
			
			if (!aluno.isEmpty()) {
				System.out.println("---- ATENDER UM ALUNO ----");
				System.out.print("Atendendo o próximo aluno... ");
				System.out.println("[ " + aluno.remove(0) + " ]");
				System.out.println("");
				
			} else {
				System.out.println("A LISTA ESTA VAZIA NAO TEM COMO CHAMA UM ALUNO");
				
			} 
			
		}
		
		public static void qtdAlunos(ArrayList<String> aluno) {
			
			System.out.println("---- QUANTIDADE DE ALUNOS ----");
			System.out.println("");
			System.out.println("Qunatidade de alunos na lista => [ " + aluno.size() + " ]");
			System.out.println("");
			
		}
		
		public static void exibirFila(ArrayList<String> alunos) {
			
		    if (!alunos.isEmpty()) {
		        System.out.println("---- LISTA DE ALUNOS (ORDEM DE ESPERA) ----");
		        for (int i = 0; i < alunos.size(); i++) {
		            System.out.println((i + 1) + "º - " + alunos.get(i));
		        }
		        System.out.println("");
		    } else {
		        System.out.println("A LISTA DE ALUNO ESTA VAZIA");
		    }
		}
		
		
		public static void filteAlunoPos(ArrayList<String> aluno) {
			
			System.out.println("--- BUSCA POR POSIÇÃO O ALUNO ---");
			System.out.println("");
	        if (!aluno.isEmpty()) {
	            System.out.print("Nome para busca: ");
	            String nameFilter = scanner.nextLine();
	            int posicao = aluno.indexOf(nameFilter);
	            
	            if (posicao != -1) {
	                System.out.println("O aluno " + nameFilter + " é o " + (posicao + 1) + "º da fila.");
	                System.out.println("");
	            } else {
	                System.out.println("Aluno não encontrado.");
	            }
	        } else {
	            System.out.println("FILA VAZIA!");
	        }
	    }

}