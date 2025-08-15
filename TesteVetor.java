package aula_ed;

public class TesteVetor {
    public static void main(String[] args) throws Exception {

        Vetor vetor = new Vetor(5);

        vetor.adiciona("elemento 1");
        vetor.adiciona("elemento 2");

        System.out.println("Quantidadde de informações no vetor: " + vetor.tamanho());

        System.out.println("Conteúdo do vetor:  " + vetor.toString());

        System.out.println("Informação no vetor na posição informada: " + vetor.busca(1));
    }
}
