package br.ucsal.fluxoconhecimento.estrutura;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class IndiceBuscaHash {

    public record Resultado(long id, double pontuacao, int semelhanca, List<String> termosEmComum) {
    }

    private final Map<String, Map<Long, Integer>> listasInvertidas = new HashMap<>();

    private final Map<Long, Map<String, Integer>> documentos = new HashMap<>();

    public synchronized void indexar(long id, Map<String, Integer> pesos) {
        remover(id);
        if (pesos.isEmpty()) {
            return;
        }
        Map<String, Integer> copia = new HashMap<>(pesos);
        documentos.put(id, copia);
        copia.forEach((termo, peso) ->
                listasInvertidas.computeIfAbsent(termo, t -> new HashMap<>()).put(id, peso));
    }

    public synchronized void remover(long id) {
        Map<String, Integer> termosAntigos = documentos.remove(id);
        if (termosAntigos == null) {
            return;
        }
        for (String termo : termosAntigos.keySet()) {
            Map<Long, Integer> lista = listasInvertidas.get(termo);
            if (lista != null) {
                lista.remove(id);
                if (lista.isEmpty()) {
                    listasInvertidas.remove(termo);
                }
            }
        }
    }

    public synchronized void limpar() {
        listasInvertidas.clear();
        documentos.clear();
    }

    public synchronized boolean contem(long id) {
        return documentos.containsKey(id);
    }

    public synchronized int totalDocumentos() {
        return documentos.size();
    }

    public synchronized int totalTermos() {
        return listasInvertidas.size();
    }

    public synchronized Set<Long> ids() {
        return Set.copyOf(documentos.keySet());
    }

    public synchronized List<Resultado> buscar(Collection<String> termosConsulta, int limite, Long ignorarId) {
        int totalDocs = documentos.size();
        Map<Long, Double> pontuacoes = new HashMap<>();
        Map<Long, Double> idfEmComum = new HashMap<>();
        Map<Long, List<String>> termosEmComum = new HashMap<>();
        double idfTotalConsulta = 0;

        for (String termo : new LinkedHashSet<>(termosConsulta)) {
            Map<Long, Integer> lista = listasInvertidas.get(termo);
            int df = lista == null ? 1 : lista.size();
            double idf = Math.log(1.0 + (double) Math.max(totalDocs, 1) / df);
            idfTotalConsulta += idf;
            if (lista == null) {
                continue;
            }
            for (Map.Entry<Long, Integer> entrada : lista.entrySet()) {
                long id = entrada.getKey();
                if (ignorarId != null && id == ignorarId) {
                    continue;
                }
                double tf = 1.0 + Math.log(entrada.getValue());
                pontuacoes.merge(id, tf * idf, Double::sum);
                idfEmComum.merge(id, idf, Double::sum);
                termosEmComum.computeIfAbsent(id, k -> new ArrayList<>()).add(termo);
            }
        }

        final double idfTotal = idfTotalConsulta;
        return pontuacoes.entrySet().stream()
                .map(e -> new Resultado(
                        e.getKey(),
                        e.getValue() / Math.sqrt(documentos.get(e.getKey()).size()),
                        (int) Math.round(100.0 * idfEmComum.get(e.getKey()) / idfTotal),
                        List.copyOf(termosEmComum.get(e.getKey()))))
                .sorted(Comparator.comparingDouble(Resultado::pontuacao).reversed()
                        .thenComparing(Resultado::id, Comparator.reverseOrder()))
                .limit(limite)
                .toList();
    }
}
