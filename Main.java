import java.util.Map;

public class Main {
    public static void main(String[] args) throws Exception {

        RegistroDeNotas registro = new RegistroDeNotas();

        Thread t1 = new Thread(new ProcessadorDeNotas("notas1.txt", registro));
        Thread t2 = new Thread(new ProcessadorDeNotas("notas2.txt", registro));
        Thread t3 = new Thread(new ProcessadorDeNotas("notas3.txt", registro));

        t1.start();
        t2.start();
        t3.start();

        Thread.sleep(10000);

        System.out.println("\nA parar o sistema\n");

        t1.interrupt();
        t2.interrupt();
        t3.interrupt();

        t1.join();
        t2.join();
        t3.join();

        System.out.println("\n - Medias Finais -");

        Map<Integer, Double> res = registro.getResultadoFinal();

        for (int id : res.keySet()) {
            System.out.printf("Aluno %d -> Média: %.2f%n", id, res.get(id));
        }
    }
}

