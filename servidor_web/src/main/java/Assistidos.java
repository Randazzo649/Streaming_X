public class Assistidos {
    private int id;
    private int id_perfil;
    private int id_filme;
    private int id_episodio;
    private int progresso;
    private boolean concluido;
    private String data_inicio;
    private String ultima_visualizacao;
    public Assistidos() {
        
    }

    public Assistidos (int id, int id_perfil, int id_filme, int id_episodio, int progresso, boolean concluido, String data_inicio, String ultima_visualizacao) {
        this.id = id;
        this.id_perfil = id_perfil;
        this.id_filme = id_filme;
        this.id_episodio = id_episodio;
        this.progresso = progresso;
        this.concluido = concluido;
        this.data_inicio = data_inicio;
        this.ultima_visualizacao = ultima_visualizacao;
    }

    public void setId(int id) {
        this.id = id ;
    }
    public void setIdPerfil(int id_perfil) {
        this.id_perfil = id_perfil ;
    }
    public void setIdFilme(int id_filme) {
        this.id_filme = id_filme ;
    }
    public void setIdEpisodio(int id_episodio) {
        this.id_episodio = id_episodio ;
    }
    public void setProgresso(int progresso) {
        this.progresso = progresso;
    }
    public void setConcluido(boolean concluido) {
        this.concluido = concluido;
    }
    public void setDataInicio(String data_inicio) {
        this.data_inicio = data_inicio;
    }
    public void setUltimaVisualizacao(String ultima_visualizacao) {
        this.ultima_visualizacao = ultima_visualizacao;
    }

    public int getId(){
        return this.id;
    }
    public int getIdPerfil(){
        return this.id_perfil;
    }
    public int getIdFilme(){
        return this.id_filme;
    }
    public int getIdEpisodio(){
        return this.id_episodio;
    }
    public int getProgresso(){
        return this.progresso;
    }
    public boolean getConcluido(){
        return this.concluido;
    }
    public String getDataInicio(){
        return this.data_inicio;
    }
    public String getUltimaVisualizacao(){
        return this.ultima_visualizacao;
    }

    public String mostrarInformacoes() {
        String informacao = "informações: \n" +
        "id: " + this.id + "\n" + 
        "id: " + this.id_perfil + "\n" +
        "id: " + this.id_filme + "\n" +  
        "id: " + this.id_episodio + "\n" +
        "id: " + this.progresso + "\n" +
        "id: " + this.concluido + "\n" +
        "id: " + this.data_inicio + "\n" +  
        "id: " + this.ultima_visualizacao;
        return informacao;
    }

}
