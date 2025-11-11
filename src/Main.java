// Importando as bibliotecas necessárias
import java.util.Scanner;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {

        // Define o Locale para aceitar ponto (.) como separador decimal
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        // 1. Perguntar quantos produtos
        System.out.println("Quantos produtos você deseja cadastrar?");
        int cont = sc.nextInt();

        // 2. Criar um array de objetos Produto
        Produto[] produtos = new Produto[cont];

        // 3. Permitir que o usuário digite nome e preço
        for (int i = 0; i < cont; i++) {

            // Consome um enter que ficou pendente
            sc.nextLine();

            System.out.println("\n--- Produto " + (i + 1) + " ---");

            System.out.print("Digite o nome do produto: ");
            String nome = sc.nextLine();

            System.out.print("Digite o preço do produto: ");
            // Lê o double do preço
            double preco = sc.nextDouble();

            // Guarda o produto criado dentro do array na posição 'i'
            produtos[i] = new Produto(nome, preco);
        }

        Produto produtoMaisCaro = null; // Guarda o objeto mais caro
        double maiorPreco = -1.0;       // Guarda o maior valor encontrado

        // 4. Imprimir todas as informações
        System.out.println("\n--- LISTA DE PRODUTOS ---");

        // Imprime as informações usando o método da classe Produto
        for (Produto p : produtos) {

            p.imprimirInformacoes();
            System.out.println("--------------------");

            // 5. Lógica para mostrar o produto mais caro
            if (p.preco > maiorPreco) {
                maiorPreco = p.preco;
                produtoMaisCaro = p;
            }
        }

        // 5. Mostrar o produto mais caro (Resultado)
        System.out.println("\n--- PRODUTO MAIS CARO ---");
        if (produtoMaisCaro != null) {
            produtoMaisCaro.imprimirInformacoes();
        } else {
            System.out.println("Nenhum produto foi cadastrado.");
        }

        //fechar o scanner
        sc.close();
    }
}
