import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner leer = new Scanner(System.in);
        System.out.println("Hello, World!");

        //Agregamos 3 elementos
        Queue<String> Documentos = new ArrayDeque<>();
        Documentos.offer("Documento1");
        Documentos.offer("Documento2");
        Documentos.offer("Documento3");

        //Atendemos al primer documento
        String docs = Documentos.poll();
        System.out.println("Se atiende al documento: "+ docs+"\n");

        //Agregamos elemento al final de la cola
        System.out.println("Agregamos un documento al final de la cola");
        Documentos.offer("Docuemto4");

        /*
        System.out.println("Ingresa documento nuevo al final de la cola: ");
        String doc = leer.nextLine();
        Documentos.offer(doc);
        */

        //Recorrido de elementos
        System.out.println("\nDocumentos en cola:");
        for (String f : Documentos) {
            System.out.println(f);
        }

    }
}
