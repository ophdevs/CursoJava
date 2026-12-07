package CursoNelioAlves.set;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class exercicio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Set<aluno> alunos = new HashSet<>();
        String[] cursos = {"A", "B", "C"};

        for (String p : cursos){ //vai rodar dentro do array de curso e passar pro outro curso
            System.out.println("Quantos alunos no curso " + p);
            int qtd = sc.nextInt();
            sc.nextLine();
            for (int i = 0; i < qtd; i++) {
                int id= sc.nextInt();
                sc.nextLine();
                alunos.add(new aluno(id, p));
            }
        }

        System.out.println("a quantidade de alunos é: " + alunos.size());
    }
}
