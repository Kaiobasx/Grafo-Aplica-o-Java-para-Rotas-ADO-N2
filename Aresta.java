public class Aresta<T> {
    private int peso;
    private Vertice<T> destino;

    public Aresta(int peso, Vertice<T> destino) {
        this.peso = peso;
        this.destino = destino;
    }

    public int getPeso() {
        return peso;
    }

    public Vertice<T> getDestino() {
        return destino;
    }
}