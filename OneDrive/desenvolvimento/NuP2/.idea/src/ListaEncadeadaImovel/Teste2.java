package ListaEncadeadaImovel;

public class Teste2 {
    public static void main(String[] args) {

        ListaEncadeadaImovel lista = new ListaEncadeadaImovel();

        lista.adicionarFinal(new NoImovel("Casa grande no centro", "residencial"));
        lista.adicionarFinal(new NoImovel("Apartamento 102", "residencial"));
        lista.adicionarFinal(new NoImovel("Loja no shopping", "comercial"));
        lista.adicionarFinal(new NoImovel("Galpão industrial", "comercial"));
        lista.adicionarFinal(new NoImovel("Casa térrea", "residencial"));

        System.out.println("Lista de imóveis:");
        lista.imprimirLista();

        lista.contarTipos();
    }
}
