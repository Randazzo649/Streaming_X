public class Filmes {
    private int id;
    private String nome;
    private String descricao;
    private String arquivo_filme;
    private String genero;
    private int nota;
    private int ano;
    private String diretor;
    private String atores;
    private int duracao;

    public Filmes(int id, String nome, String descricao, String arquivo_filme, String genero, int nota, int ano, String diretor, String atores, int duracao){
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.genero = genero;
        this.ano = ano;
        this.nota = nota;
        this.diretor = diretor;
        this.atores = atores;
        this.duracao = duracao;
        this.arquivo_filme = arquivo_filme;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return this.nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return this.descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getArquivo_filme() {
        return this.arquivo_filme;
    }

    public void setArquivo_filme(String arquivo_filme) {
        this.arquivo_filme = arquivo_filme;
    }

    public String getGenero() {
        return this.genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getNota() {
        return this.nota;
    }

    public void setNota(int nota) {
        this.nota = nota;
    }

    public int getAno() {
        return this.ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public String getDiretor() {
        return this.diretor;
    }

    public void setDiretor(String diretor) {
        this.diretor = diretor;
    }

    public String getAtores() {
        return this.atores;
    }

    public void setAtores(String atores) {
        this.atores = atores;
    }

    public int getDuracao() {
        return this.duracao;
    }

    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }
}
