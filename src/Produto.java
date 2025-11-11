public class Produto {

    // --- Atributos ---
    private String nome;
    public double preco;

    // Isso define os valores quando o objeto é criado
    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    // --- Método ---
    // Este é o método solicitado na imagem
    public void imprimirInformacoes() {
        // Imprime o nome e o preço do produto no console
        System.out.println("Nome do Produto: " + this.nome);
        System.out.println("Preço: R$ " + this.preco);
    }
}
