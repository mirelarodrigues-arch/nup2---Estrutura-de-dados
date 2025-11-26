package FilaVenda;

public class Venda {
    private String data;
    private String observacoes;

    private Produto[] produtos;
    private int quantidade;

    public Venda(String data, String observacoes) {
        this.data = data;
        this.observacoes = observacoes;

        this.produtos = new Produto[10];
        this.quantidade = 0;
    }

    public void adicionarProduto(Produto p) {
        if (p == null) return;
        if (quantidade < produtos.length) {
            produtos[quantidade] = p;
            quantidade++;
        } else {
            System.out.println("Vetor cheio! Não é possível adicionar mais produtos.");
        }
    }

    public String getData() {
        return data;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public Produto[] getProdutos() {
        Produto[] preenchidos = new Produto[quantidade];
        for (int i = 0; i < quantidade; i++) {
            preenchidos[i] = produtos[i];
        }
        return preenchidos;
    }

    public int getQuantidadeProdutos() {
        return quantidade;
    }
}
