public class Nodo {
    private int id;
    private int combustivel;
    private int tempoEntrada;
    private Nodo proximo;

    public Nodo(int id, int combustivel, int tempoEntrada) {
        this.id = id;
        this.combustivel = combustivel;
        this.tempoEntrada = tempoEntrada;
        proximo = null;
    }

    public int getId() { return id; }

    public int getCombustivel() { return combustivel; }

    public void setCombustivel(int combustivel) {
        this.combustivel = combustivel;
    }

    public int getTempoEntrada() { return tempoEntrada; }

    public void setTempoEntrada(int tempoEntrada) {
        this.tempoEntrada = tempoEntrada;
    }

    public Nodo getProximo() { return proximo; }

    public void setProximo(Nodo proximo) {
        this.proximo = proximo;
    }
}