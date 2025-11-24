class Produto {

    private String nome;
    private double preco;
    private int quantidadeEstoque;

    public Produto(String nome, double preco, int quantidadeEstoque) {
        this.nome = nome;
        this.preco = preco;
        this.quantidadeEstoque = quantidadeEstoque;
    }

    public String getNome() {
        return this.nome;
    }

    public double getPreco() {
        return this.preco;
    }

    public int getQuantidadeEstoque() {
        return this.quantidadeEstoque;
    }

    public void setNome(String novoNome) {
        this.nome = novoNome;
    }

    public void setPreco(double novoPreco) {
        if (novoPreco >= 0) {
            this.preco = novoPreco;
        } else {
            System.out.println("\n-> ERRO: Preço não pode ser negativo.");
        }
    }

    public void setQuantidadeEstoque(int novaQuantidade) {
        if (novaQuantidade >= 0) {
            this.quantidadeEstoque = novaQuantidade;
        } else {
            System.out.println("\n-> ERRO: A quantidade em estoque não pode ser negativa.");
        }
    }

    public void exibirInformacoes() {
        System.out.println("\n--- INFORMAÇÕES DO PRODUTO ---");
        System.out.println("Nome: " + getNome());
        System.out.printf("Preço: R$ %.2f\n", getPreco());
        System.out.println("Quantidade em Estoque: " + getQuantidadeEstoque() + " unidades");
    }
}

public class AppProduto {

    public static void main(String[] args) {
        System.out.println("--- DEMONSTRAÇÃO DE GETTERS E SETTERS ---");

        Produto feijao = new Produto("Feijão Preto 1kg", 6.00, 80);

        System.out.println("\nESTADO INICIAL:");
        System.out.printf("Preço atual (Getter): R$ %.2f\n", feijao.getPreco());

        feijao.setPreco(3.75);
        feijao.setQuantidadeEstoque(150);
        feijao.setNome("Feijão Preto Tipo 1 (Promo)");

        System.out.println("\nESTADO APÓS SETTERS:");
        System.out.println("Nome atual (Getter): " + feijao.getNome());
        System.out.printf("Novo preço (Getter): R$ %.2f\n", feijao.getPreco());

        feijao.exibirInformacoes();
    }
}
