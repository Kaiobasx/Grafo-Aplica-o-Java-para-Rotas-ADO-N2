import java.util.List;

public class Caminho<T> implements Comparable<Caminho<T>> {
    private List<Vertice<T>> sequencia;
    private int distanciaTotal;

    public Caminho(List<Vertice<T>> sequencia, int distanciaTotal) {
        this.sequencia = sequencia;
        this.distanciaTotal = distanciaTotal;
    }

    public int getDistanciaTotal() {
        return distanciaTotal;
    }

    public String obterTrajetoFormatado() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < sequencia.size(); i++) {
            sb.append(sequencia.get(i).getDado());
            if (i < sequencia.size() - 1) {
                sb.append(" -> ");
            }
        }
        return sb.toString();
    }

    @Override
    public int compareTo(Caminho<T> outro) {
        return Integer.compare(this.distanciaTotal, outro.distanciaTotal);
    }
}