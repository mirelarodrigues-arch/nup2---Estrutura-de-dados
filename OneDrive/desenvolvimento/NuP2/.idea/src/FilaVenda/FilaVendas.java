package FilaVenda;

public class FilaVendas {
    private NoVenda inicio;
    private NoVenda fim;

    public FilaVendas() {
        this.inicio = null;
        this.fim = null;
    }

    public void enfileirar(Venda venda) {
        NoVenda novo = new NoVenda(venda);

        if (inicio == null) {
            inicio = novo;
            fim = novo;
        } else {
            fim.proximo = novo;
            fim = novo;
        }
    }

    public Venda desenfileirar() {
        if (inicio == null) {
            return null;
        }

        Venda venda = inicio.venda;
        inicio = inicio.proximo;

        if (inicio == null) {
            fim = null;
        }

        return venda;
    }

    public boolean vazia() {
        return inicio == null;
    }

    public void imprimirFila() {
        NoVenda atual = inicio;

        while (atual != null) {
            System.out.println("Data: " + atual.venda.getData());
            System.out.println("Obs: " + atual.venda.getObservacoes());
            System.out.println("Produtos:");

            for (Produto p : atual.venda.getProdutos()) {
                System.out.println(" - " + p.getNome() + " | R$ " + p.getValor());
            }

            System.out.println("---------------------------------");
            atual = atual.proximo;
        }
    }
}
