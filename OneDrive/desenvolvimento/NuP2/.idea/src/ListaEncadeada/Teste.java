package ListaEncadeada;

public class Teste {
    public static void main(String[] args) {

        ListaEncadeadaAluno lista = new ListaEncadeadaAluno();

        lista.adicionarFinal(new NoAluno("Hilario", 10.0));
        lista.adicionarFinal(new NoAluno("Mirela", 9.5));
        lista.adicionarFinal(new NoAluno("Maria", 5.4));
        lista.adicionarFinal(new NoAluno("João", 3.0));

        System.out.println("Lista de alunos:");
        lista.imprimirLista();
    }
}
