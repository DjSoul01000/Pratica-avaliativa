package peformaceGO01;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Menu {

	
		private static final Scanner leia = new Scanner (System.in);
//		private static final ContaController contaController = new ContaController();
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		

			int opcao;
			

			
//			criarContasTeste();
			
			while(true) {
				System.out.println("**********************************");
				System.out.println("                                  ");
				System.out.println("     Notebook Generations         ");
				System.out.println("                                  ");
				System.out.println("**********************************");
				System.out.println("                                  ");
				System.out.println("1- Criar conta");
				System.out.println("2- Listar Produtos");
				System.out.println("3- Cadastrar Produtos");
				System.out.println("4- Atualizar produto");
				System.out.println("5- Deletar produto");
				System.out.println("0- Sair");
				System.out.println("                                  ");
				System.out.println("Entre com a opção desejada");
				System.out.println("                                   ");
			
				try { 
					opcao=leia.nextInt();
					leia.nextLine();
					}catch(InputMismatchException e) {
						opcao = -1;
						System.out.println("Digite um numero inteiro entre 1 e 8");
						leia.nextLine();
					}
				
				
				if(opcao ==0) {
					System.out.println("\nNotebooks Generations, o melhor com o melhor preço!");
					
					leia.close();
					System.exit(0);				
				}
			
			 switch (opcao) {
			 
			 case 1:
				 System.out.println("Criar Conta:\n\n");
				 break;
			 case 2:
				 System.out.println("Listar Produtos:\n\n");
				 break;
			 case 3:
				 System.out.println("Cadastrar Produtos:\n\n");
				 break;
			 case 4:
				 System.out.println("Atualizar Produtos:\n\n");
				 break;
			 case 5:
				 System.out.println("Deletar Produtos:\n\n");
				 break;
			default:
				System.out.println("Opção invalida!\n");
				break;		 
			 
			 }	
			
			}
				
	}
}


