import java.util.LinkedList;
import java.util.Queue;

public class cinco {
    public static void main(String[] args) {

        Queue<String> fila = new LinkedList<>();

        fila.add("Cliente 1");
        fila.add("Cliente 2");
        fila.add("Cliente 3");
        fila.add("Cliente 4");
        fila.add("Cliente 5");

        System.out.println("Próximo cliente: " + fila.peek());

        System.out.println("Atendendo: " + fila.poll());
        System.out.println("Atendendo: " + fila.poll());

        System.out.println("Fila atualizada:");
        System.out.println(fila);
    }
}