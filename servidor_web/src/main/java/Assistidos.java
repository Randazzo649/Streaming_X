public class Assistidos {
    private int id;
    private int idPerfil;
    private int idFilme;
    private int idEpisodio;
    private int progresso;
    private boolean concluido;
    private String dataInicio;
    private String ultimaVisualizacao;
    public Assistidos() {
        
    }

    public Assistidos (int id, int idPerfil, int idFilme, int idEpisodio, int progresso, boolean concluido, String dataInicio, String ultimaVisualizacao) {
        this.id = id;
        this.idPerfil = idPerfil;
        this.idFilme = idFilme;
        this.idEpisodio = idEpisodio;
        this.progresso = progresso;
        this.concluido = concluido;
        this.dataInicio = dataInicio;
        this.ultimaVisualizacao = ultimaVisualizacao;
    }

    public void setId(int id) {
        return.id = id ;
    }
    public void setIdPerfil(int idPerfil) {
        return.idPerfil = idPerfil ;
    }
    public void setIdFilme(int idFilme) {
        return.idFilme = idFilme ;
    }
    public void setIdEpisodio(int idEpisodio) {
        return.idEpisodio = idEpisodio ;
    }
    public void setProgresso(int progresso) {
        return.progresso = progresso;
    }
    public void setConcluido(int concluido) {
        return.concluido = concluido;
    }
    public void setDataInicio(int dataInicio) {
        return.dataInicio = dataInicio;
    }
    public void setUltimaVisualizacao(int ultimaVisualizacao) {
        return.ultimaVisualizacao = ultimaVisualizacao;
    }

    public String getId(){
        return this.id;
    }
    public String getIdPerfil(){
        return this.idPerfil;
    }
    public String getIdFilme(){
        return this.idFilme;
    }
    public String getIdEpisodio(){
        return this.idEpisodio;
    }
    public String getProgresso(){
        return this.progresso;
    }
    public String getConcluido(){
        return this.concluido;
    }
    public String getDataInicio(){
        return this.dataInicio;
    }
    public String getUltimaVisualizacao(){
        return this.ultimaVisualizacao;
    }

    public String mostrarInformacoes() {
        String informacao = "informações: \n" +
        "id: " + this.id + "\n" + 
        "id: " + this.idPerfil + "\n" +
        "id: " + this.idFilme + "\n" +  
        "id: " + this.idEpisodio + "\n" +
        "id: " + this.progresso + "\n" +
        "id: " + this.concluido + "\n" +
        "id: " + this.dataInicio + "\n" +  
        "id: " + this.ultimaVisualizacao;

    }

}
