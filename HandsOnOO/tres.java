
import java.util.HashSet;

public class tres {
    public static void main(String[] args) {

        HashSet<String> alunos = new HashSet<>();

        alunos.add("Ana");
        alunos.add("Carlos");
        alunos.add("Maria");
        alunos.add("Ana");
        alunos.add("Carlos");

        System.out.println("Lista final sem repetições: ");
        for (String string : alunos) {
            System.out.println(string);
        }
        
        System.out.println("Quantidade de alunos presentes: " + alunos.size());
    }
}