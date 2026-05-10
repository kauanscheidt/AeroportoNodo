public class Fila {

    private Nodo inicio;
    private Nodo fim;
    private int tamanho;

    public Fila() {
        inicio = null;
        fim = null;
        tamanho = 0;
    }

    public void enqueue(int id, int combustivel, int tempo) {
        Nodo novo = new Nodo(id, combustivel, tempo);

        if (inicio == null) {
            inicio = novo;
            fim = novo;
        } else {
            fim.setProximo(novo);
            fim = novo;
        }
        tamanho++;
    }

    public Nodo dequeue() {
        if (inicio == null) return null;

        Nodo aux = inicio;
        inicio = inicio.getProximo();

        if (inicio == null) {
            fim = null;
        }
        tamanho--;
        return aux;
    }

    public Nodo removerPorId(int id) {
        if (inicio == null) return null;

        if (inicio.getId() == id) return dequeue();

        Nodo ant = inicio;
        while (ant.getProximo() != null) {
            if (ant.getProximo().getId() == id) {
                Nodo removido = ant.getProximo();
                ant.setProximo(removido.getProximo());

                if (removido == fim) fim = ant;

                tamanho--;
                return removido;
            }
            ant = ant.getProximo();
        }
        return null;
    }

    public boolean vazia() {
        return inicio == null;
    }

    public Nodo getInicio() { return inicio; }

    public Nodo getFim() { return fim; }

    public int getTamanho() { return tamanho; }

}