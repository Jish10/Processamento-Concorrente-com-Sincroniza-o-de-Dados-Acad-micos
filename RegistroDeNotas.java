import java.util.HashMap;
import java.util.Map;

public class RegistroDeNotas {

    private Map<Integer, Double> medias = new HashMap<>();
    private Map<Integer, Integer> contagem = new HashMap<>();

    public synchronized void atualizarMedia(int id, double nota) {
        double soma = medias.getOrDefault(id, 0.0);
        int qtd = contagem.getOrDefault(id, 0);

        soma += nota;
        qtd++;

        medias.put(id, soma);
        contagem.put(id, qtd);

        System.out.println("Aluno " + id + " recebeu nota " + nota);
    }

    public synchronized Map<Integer, Double> getResultadoFinal() {
        Map<Integer, Double> resultado = new HashMap<>();

        for (int id : medias.keySet()) {
            resultado.put(id, medias.get(id) / contagem.get(id));
        }

        return resultado;
    }
}
