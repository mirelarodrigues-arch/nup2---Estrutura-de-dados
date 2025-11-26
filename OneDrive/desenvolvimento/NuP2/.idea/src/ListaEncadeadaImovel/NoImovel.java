package ListaEncadeadaImovel;

public class NoImovel {
    private String descricao;
    private String tipo;
    private NoImovel proximo;

    public NoImovel(String descricao, String tipo) {
        this.descricao = descricao;
        this.tipo = tipo.toLowerCase();
        this.proximo = null;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getTipo() {
        return tipo;
    }

    public NoImovel getProximo() {
        return proximo;
    }

    public void setProximo(NoImovel proximo) {
        this.proximo = proximo;
    }
}
