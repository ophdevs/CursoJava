package CursoNelioAlves.set;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class exercicio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Set<Integer> alunos = new HashSet<>();

        System.out.println("Alunos curso A? ");
        int qnt = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < qnt; i++){
            int aluno = sc.nextInt();
            sc.nextLine();
            alunos.add(aluno);
        }

        System.out.println("Alunos curso B? ");
        int qnt2 = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < qnt2; i++){
            int aluno = sc.nextInt();
            sc.nextLine();
            alunos.add(aluno);
        }

        System.out.println("Alunos curso c? ");
        int qnt3 = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < qnt3; i++){
            int aluno = sc.nextInt();
            sc.nextLine();
            alunos.add(aluno);
        }

        System.out.println("a quantidade de alunos é: " + alunos.size());
    }
}
