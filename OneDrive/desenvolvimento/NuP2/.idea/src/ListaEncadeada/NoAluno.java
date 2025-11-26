package ListaEncadeada;

public class NoAluno {
    private String nome;
    private double media;
    private NoAluno proximo;

    public NoAluno(String nome, double media) {
        this.nome = nome;
        this.media = media;
        this.proximo = null;
    }

    public String getNome() {
        return nome;
    }

    public double getMedia() {
        return media;
    }

    public NoAluno getProximo() {
        return proximo;
    }

    public void setProximo(NoAluno proximo) {
        this.proximo = proximo;
    }
}
