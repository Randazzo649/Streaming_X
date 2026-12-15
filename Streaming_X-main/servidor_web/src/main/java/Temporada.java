public class Temporada {
    private int id;
    private String nome;
    private int id_serie;

    public Temporada() {
    }

    public Temporada(int id, String nome, int id_serie) {
        this.id = id;
        this.nome = nome;
        this.id_serie = id_serie;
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

    public int getId_serie() {
        return this.id_serie;
    }

    public void setId_serie(int id_serie) {
        this.id_serie = id_serie;
    }

    public String mostrarInformacoes() {
        String informacao = "Informações: \n" +
                "ID: " + this.id + "\n" +
                "Nome: " + this.nome + "\n" +
                "ID Série: " + this.id_serie;
        return informacao;
    }
}