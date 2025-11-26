package FilaVenda;

public class NoVenda {
    private Venda venda;
    private NoVenda proximo;

    public NoVenda(Venda venda) {
        this.venda = venda;
        this.proximo = null;
    }

    public Venda getVenda() {
        return venda;
    }

    public NoVenda getProximo() {
        return proximo;
    }

    public void setProximo(NoVenda proximo) {
        this.proximo = proximo;
    }
    public void setVenda(){
        this.venda = venda;
    }
}