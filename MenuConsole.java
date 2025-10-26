import java.util.Scanner;
import java.util.Deque;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

public class MenuConsole {

/* Implemente em Java uma pilha de títulos de livros usando exclusivamente a classe java.util.Deque,
do Java Collections Framework, com tamanho dinâmico (sem limite de capacidade).

Requisitos Mínimos (obrigatórios):

Armazenar apenas o título do livro (String digitada pelo usuário).
Tratar Stack Underflow e Stack Overflow, exibindo também mensagem apropriada.
Permitir remover múltiplos livros de uma vez (quantidade escolhida pelo usuário)
Fornecer menu no console com as ações:

       1. Colocar livro na pilha
    *  2. Retirar livro(s) da pilha (usuário informa quantos deseja remover)
    *  3. Ver título do livro do topo da fila
    *  4. Quantidade de livros que estão empilhados
    *  5. Mostrar todos os títulos de livros que estão empilhados 
	
Restrições Técnicas:

Use a interface java.util.Deque do Java Collections Framework
Implementações aceitas: ArrayDeque ou LinkedList
O tamanho da pilha deve ser dinâmico (crescer conforme necessário)
NÃO use a classe java.util.Stack
	*/

    //Atributos
    Scanner scanner = new Scanner(System.in);
    Deque<String> pilhaLivros = new ArrayDeque<String>();

    public void menuPrincipal(){
        int opcao;
        System.out.print("\n1. Colocar livro\n2. Retirar livro\n3. Ver título do livro do topo da fila\n" +
                "4. Quantidade de livros que estão empilhados\n5. Mostrar todos os títulos de livros que estão" +
                " empilhados\n\nEscolha uma opção: ");
        do{
            opcao = scanner.nextInt();
            if(opcao<1 || opcao>5){
                System.out.print("Opção inválida! Escolha uma opção entre 1 e 5: ");
            }
        }while(opcao<1 || opcao >5);

        scanner.nextLine();             //Limpa o buffer

        switch(opcao){
            case 1:
                colocarLivro();
                break;
            case 2:
                retirarLivro();
                break;
            case 3:
                livroDoTopo();
                break;
            case 4:
                qtdLivrosEmpilhados();
                break;
            case 5:
                mostrarLivrosEmpilhados();
                break;
        }
    }
	
	public void colocarLivro(){
		System.out.print("Informe o nome do livro: ");
		String livro = scanner.nextLine();
		pilhaLivros.add(livro);
		System.out.print("\nO livro " + livro + " foi adicionado à pilha de livros!\n\n");
		menuPrincipal();
	}

	public void mostrarLivrosEmpilhados(){
		if(!pilhaLivros.isEmpty()){

            List<String> lista = new ArrayList<>(pilhaLivros);

			System.out.println("\nLivros empilhados:\n");
			for(int i = lista.size()-1; i>=0; i--){
				System.out.println(lista.get(i));
			}
			System.out.println("\n");
		}else{
			System.out.println("\nA pilha está vazia!\n");
		}
	menuPrincipal();
	}

	public void retirarLivro(){
		if(pilhaLivros.isEmpty()){
			System.out.println("StackUnderflowError: A pilha está vazia!\n");
            menuPrincipal();
		}
		
		System.out.print("Quantos livros deseja retirar? ");
		int quantidade;

        do{
            quantidade = scanner.nextInt();
        }while (quantidade <1 || quantidade > 5);
				
		for (int i=0; i<quantidade; i++){
			if(pilhaLivros.isEmpty()){
				System.out.println("Todos os livros foram removidos!\n");
				menuPrincipal();
			}
			String removido = pilhaLivros.remove();
			System.out.println("O livro " + removido + " foi removido.\n");
		}
	}

    public void livroDoTopo(){
        if(!pilhaLivros.isEmpty()){
            String livro = pilhaLivros.peek();
            System.out.println("\n" + livro + " está no topo da pilha!\n");
        }else{
            System.out.println("\nA pilha está vazia!\n");
        }
        menuPrincipal();
    }

    public void qtdLivrosEmpilhados(){
        int qtd = pilhaLivros.size();
        System.out.println("\nQuantidade de livros empilhados: " + qtd + "\n");
        menuPrincipal();
    }
}