package ListaEncadeada;
public class ListaEncadeadaAluno {

    private NoAluno cabeca;
    private int tamanho;

    public ListaEncadeadaAluno() {
        this.cabeca = null;
        this.tamanho = 0;
    }

    public void adicionarFinal(NoAluno novo) {
        if (cabeca == null) {
            cabeca = novo;
        } else {
            NoAluno atual = cabeca;
            while (atual.getProximo() != null) {
                atual = atual.getProximo();
            }
            atual.setProximo(novo);
        }
        tamanho++;
    }

    public void imprimirLista() {
        if (cabeca == null) {
            System.out.println("A lista está vazia.");
            return;
        }

        NoAluno atual = cabeca;
        while (atual != null) {
            System.out.println("Nome: " + atual.getNome() +
                    " | Média: " + atual.getMedia());
            atual = atual.getProximo();
        }
    }

    public int getTamanho() {
        return tamanho;
    }
}
