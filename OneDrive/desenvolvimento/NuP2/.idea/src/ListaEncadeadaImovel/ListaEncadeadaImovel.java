package ListaEncadeadaImovel;

public class ListaEncadeadaImovel {
    private NoImovel cabeca;
    private int tamanho;

    public ListaEncadeadaImovel() {
        this.cabeca = null;
        this.tamanho = 0;
    }

    public void adicionarFinal(NoImovel no) {
        if (cabeca == null) {
            cabeca = no;
        } else {
            NoImovel atual = cabeca;
            while (atual.getProximo() != null) {
                atual = atual.getProximo();
            }
            atual.setProximo(no);
        }
        tamanho++;
    }

    public void imprimirLista() {
        NoImovel atual = cabeca;

        while (atual != null) {
            System.out.println("Descrição: " + atual.getDescricao() +
                    " | Tipo: " + atual.getTipo());
            atual = atual.getProximo();
        }
    }

    public void contarTipos() {
        int residencial = 0;
        int comercial = 0;

        NoImovel atual = cabeca;

        while (atual != null) {
            if (atual.getTipo().equals("residencial")) {
                residencial++;
            } else if (atual.getTipo().equals("comercial")) {
                comercial++;
            }
            atual = atual.getProximo();
        }

        System.out.println("\nQuantidade por tipo:");
        System.out.println("Residenciais: " + residencial);
        System.out.println("Comerciais: " + comercial);
    }
}

