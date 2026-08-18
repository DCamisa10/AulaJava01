public class Main {
    public static void main(String[] args) {

        aula aula1 = new aula();
        aula1.titulo = "Introdução à POO";
        aula1.conteudo = "PDF";

        Curso sistemasDaInformacao = new Curso();
        sistemasDaInformacao.aulas.add(aula1);
        sistemasDaInformacao.titulo = "SI";
        sistemasDaInformacao.descricao = "Melhor curso";
        sistemasDaInformacao.instrutorResponsavel = "Lucas";

        aluno daniel = new aluno();
        daniel.nome = "Daniel";
        daniel.email = "daniel@gmail.com";

        turma siz = new turma();
        siz.sigla = "2SIZ";
        siz.curso = sistemasDaInformacao;
        siz.alunos.add(daniel);

        System.out.println(siz.alunos.get(0).nome);
        System.out.println(siz.curso.titulo);

        progresso progresso = new progresso();
        progresso.aulaAtual = aula1;

    }
}