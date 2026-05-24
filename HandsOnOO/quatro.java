import java.util.HashMap;
import java.util.Scanner;

public class quatro {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashMap<Integer, String> alunos = new HashMap<>();

        alunos.put(101, "Ana");
        alunos.put(102, "Carlos");
        alunos.put(103, "Maria");

        System.out.println("Alunos cadastrados:");
        System.out.println(alunos);

        System.out.print("Digite a matrícula para buscar: ");
        int busca = sc.nextInt();

        if (alunos.containsKey(busca)) {
            System.out.println("Aluno encontrado: " + alunos.get(busca));
        } else {
            System.out.println("Aluno não encontrado.");
        }

        System.out.print("Digite a matrícula para remover: ");
        int remover = sc.nextInt();

        alunos.remove(remover);

        System.out.println("Lista atualizada:");
        System.out.println(alunos);

        sc.close();
    }  
}
