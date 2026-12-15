public class Serie {
    private int id;
    private String nome;
    private String descricao;
    private String genero;
    private int nota;
    private int ano;
    private String diretor;
    private String atores;

    public Serie(){

    }
    public Serie(int id, String nome, String descricao, String genero, int nota, int ano, String diretor, String atores){
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.genero = genero;
        this.nota = nota;
        this.ano = ano;
        this.diretor = diretor;
        this.atores = atores;
    }
    public int getId(){
        return this.id;
    }
    public void setId(int id){
        this.id = id;
    }
    public String getNome(){
        return this.nome;
    }
    public void setNome(String nome){
        this.nome =nome;
    }
    public String getDescricao(){
        return this.descricao;
    }
    public void setDescricao(String descricao){
        this.descricao = descricao;
    }
    public String getGenero(){
        return this.genero;
    }
    public void setGenero(String genero){
        this.genero = genero;
    }
    public int getNota(){
        return this.nota;
    }
    public void setNota(int nota){
        this.nota = nota;
    }
    public int getAno(){
        return this.ano;
    }
    public void setAno(int ano){
        this.ano = ano;
    }
    public String getDiretor(){
        return this.diretor;
    }
    public void setDiretor(String diretor){
        this.diretor = diretor;
    }
    public String getAtores(){
        return this.atores;
    }
    public void setAtores(String atores){
        this.atores = atores;
    }

    public String todasInformacoes(){
        String informacao = "Informações: \n" +
                "Nome: " + this.nome + "\n" +
                "Descrição: " + this.descricao + "\n" +
                "Gênero: " + this.genero + "\n" +
                "Nota: " + this.nota + "\n" +
                "Ano: " + this.ano + "\n" +
                "Diretor: " + this.diretor + "\n" +
                "Atores: " + this.atores;
        return informacao;
    }
}