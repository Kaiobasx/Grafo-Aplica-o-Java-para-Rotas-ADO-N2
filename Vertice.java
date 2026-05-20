import java.util.ArrayList;
import java.util.List;

public class Vertice<T> {
    private T dado;
    private List<Aresta<T>> arestas;

    public Vertice(T dado) {
        this.dado = dado;
        this.arestas = new ArrayList<>();
    }

    public void adicionaAresta(Aresta<T> aresta) {
        this.arestas.add(aresta);
    }

    public T getDado() {
        return dado;
    }

    public List<Aresta<T>> getArestas() {
        return arestas;
    }
}