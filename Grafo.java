import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Grafo<T> {
    private List<Vertice<T>> vertices;

    public Grafo() {
        this.vertices = new ArrayList<>();
    }

    public void adicionaVertice(T dado) {
        Vertice<T> novoVertice = new Vertice<>(dado);
        this.vertices.add(novoVertice);
    }

    public Vertice<T> obterVertice(T dado) {
        for (Vertice<T> v : vertices) {
            if (v.getDado().equals(dado)) {
                return v;
            }
        }
        return null;
    }

    public void adicionaAresta(int peso, T dadoOrigem, T dadoDestino) {
        Vertice<T> origem = obterVertice(dadoOrigem);
        Vertice<T> destino = obterVertice(dadoDestino);

        if (origem != null && destino != null) {
            origem.adicionaAresta(new Aresta<>(peso, destino));
        }
    }

    public void buscarMelhoresCaminhos(T origem, T destino) {
        Vertice<T> vOrigem = obterVertice(origem);
        Vertice<T> vDestino = obterVertice(destino);

        if (vOrigem == null || vDestino == null) {
            System.out.println("Erro: Ponto de partida ou chegada não encontrado no mapa.");
            return;
        }

        List<Caminho<T>> todosCaminhos = new ArrayList<>();
        List<Vertice<T>> caminhoAtual = new ArrayList<>();
        Set<Vertice<T>> visitados = new HashSet<>();

        caminhoAtual.add(vOrigem);
        visitados.add(vOrigem);

        dfs(vOrigem, vDestino, visitados, caminhoAtual, 0, todosCaminhos);

        if (todosCaminhos.isEmpty()) {
            System.out.println("Nenhum caminho encontrado entre " + origem + " e " + destino + ".");
            return;
        }

        Collections.sort(todosCaminhos);

        int limite = Math.min(3, todosCaminhos.size());

        System.out.println("Foram encontrados " + todosCaminhos.size() + " caminhos no total.");
        System.out.println("Apresentando as " + limite + " melhores opções (mais curtas):\n");

        for (int i = 0; i < limite; i++) {
            Caminho<T> c = todosCaminhos.get(i);
            System.out.println("Opção " + (i + 1) + ":");
            System.out.println("Trajeto: " + c.obterTrajetoFormatado());
            System.out.println("Distância Total: " + c.getDistanciaTotal() + " Metros\n");
        }
    }

    private void dfs(Vertice<T> atual, Vertice<T> destino, Set<Vertice<T>> visitados,
            List<Vertice<T>> caminhoAtual, int distanciaAtual, List<Caminho<T>> todosCaminhos) {

        if (atual.equals(destino)) {
            todosCaminhos.add(new Caminho<>(new ArrayList<>(caminhoAtual), distanciaAtual));
            return;
        }

        for (Aresta<T> aresta : atual.getArestas()) {
            Vertice<T> proximo = aresta.getDestino();
            if (!visitados.contains(proximo)) {
                visitados.add(proximo);
                caminhoAtual.add(proximo);

                dfs(proximo, destino, visitados, caminhoAtual, distanciaAtual + aresta.getPeso(), todosCaminhos);

                caminhoAtual.remove(caminhoAtual.size() - 1);
                visitados.remove(proximo);
            }
        }
    }
}