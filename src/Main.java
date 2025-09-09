import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Quantos alunos deseja adicionar? ");
        int qntdAlunos = scan.nextInt();
        scan.nextLine();
        System.out.println("quantas provas cada aluno fez?");
        int qntdNotas = scan.nextInt();
        scan.nextLine();
        aluno[] alunos = new aluno[qntdAlunos];

        for (int i = 0; i < qntdAlunos; i++) {
            System.out.println("=-=-=-Cadastro do aluno " + (i + 1) + "-=-=-=");
            System.out.println("me diga o nome do aluno:");
            String nome = scan.nextLine();
            System.out.println("Agora me diga a turma do aluno: ");
            String turma = scan.nextLine();

            alunos[i] = new aluno(nome, turma, qntdNotas);

            for (int j = 0; j < qntdNotas; j++) {
                double nota;
                do {
                    System.out.println("Digite a nota " + (j + 1) + " do aluno " + nome + ": ");
                    nota = scan.nextDouble();
                    if (nota < 0 || nota > 10) {
                        System.out.println("Nota inválida! Digite um valor entre 0 e 10.");
                    }
                } while (nota < 0 || nota > 10);

                alunos[i].setNota(j, nota);
            }
            scan.nextLine();
        }
        scan.close();
        for (int i = 0; i < qntdAlunos; i++) {

            System.out.println("=-=-=- ALUNOS CADASTRADOS -=-=-=");

            System.out.println("Nome: " + alunos[i].getNome());
            System.out.println("Turma: " + alunos[i].getTurma());
            System.out.print("notas:");
            for (int j = 0; j < qntdNotas; j++) {
                System.out.print("|"+alunos[i].getNota()[j]+"|");
            }
            System.out.println();
            alunos[i].calcularMedia();
            System.out.println("Média: " + alunos[i].getMedia());
        }









    }
    public static class aluno {
        private String nome;
        private String turma;
        private double []nota;
        private static int qntdAlunos;
        private double media;


        aluno(String nome, String turma, int qtdNotas){
            this.nome = nome;
            this.turma = turma;
            this.nota = new double[qtdNotas];
        }
        public void calcularMedia(){
            double soma = 0;
            for (double v : nota) {
                soma += v;
            }
            media = soma/nota.length;
        }

        public double[] getNota() {
            return nota;
        }

        public void setNota(int indice, double valor) {
            if (valor >= 0 && valor <= 10) {
                this.nota[indice] = valor;
            }
        }

        public double getMedia() {
            return media;
        }

        public String getNome() {
            return nome;
        }

        public String getTurma() {
            return turma;
        }
    }
}