import java.io.BufferedReader;
import java.io.FileReader;

public class ProcessadorDeNotas implements Runnable {

    private String arquivo;
    private RegistroDeNotas registro;

    public ProcessadorDeNotas(String arquivo, RegistroDeNotas registro) {
        this.arquivo = arquivo;
        this.registro = registro;
    }

    @Override
    public void run() {
        try (BufferedReader br = new BufferedReader(new FileReader(arquivo))) {

            String linha;

            while ((linha = br.readLine()) != null) {

                if (Thread.currentThread().isInterrupted()) {
                    System.out.println("Parando " + arquivo);
                    break;
                }

                String[] partes = linha.split(",");
                int id = Integer.parseInt(partes[0].split(":")[1].trim());
                double nota = Double.parseDouble(partes[3].split(":")[1].trim());

                System.out.println(arquivo + " -> " + linha);

                registro.atualizarMedia(id, nota);

                Thread.sleep(50);
            }

        } catch (Exception e) {
            System.out.println("Erro em " + arquivo);
        }
    }
}
