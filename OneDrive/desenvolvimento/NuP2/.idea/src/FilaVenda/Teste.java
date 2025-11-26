package FilaVenda;

public class Teste {
    public static void main(String[] args) {

        FilaVendas fila = new FilaVendas();

        Venda v1 = new Venda("20/11/2025", "Cliente pagou à vista");
        v1.adicionarProduto(new Produto("Arroz", 15.00));
        v1.adicionarProduto(new Produto("Feijão", 12.00));

        Venda v2 = new Venda("21/11/2025", "Entrega agendada");
        v2.adicionarProduto(new Produto("Detergente", 3.50));

        fila.enfileirar(v1);
        fila.enfileirar(v2);

        System.out.println("FILA DE VENDAS:");
        fila.imprimirFila();
    }
}