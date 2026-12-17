public class Perfil {
    private int id_usuario;
    private int id;
    private String nome;
    private String foto;
    public Perfil(){
        
    }
    public Perfil(int id_usuario, int id, String nome, String foto){
        this.id_usuario = id_usuario;
        this.id = id;
        this.nome = nome;
        this.foto = foto;
    }
    public int getIdUsuario(){
        return this.id_usuario;
    }
    public void setIdUsuario(int id_usuario){
        this.id_usuario = id_usuario;
    }
    public int getIdPerfil(){
        return this.id;
    }
    public void setIdPerfil(int id){
        this.id = id;
    }
    public String getNome(){
        return this.nome;
    }
    public void setNome(String nome){
        this.nome = nome;
    }
    public String getFoto(){
        return this.foto;
    }
    public void setFoto(String foto){
        this.foto = foto;
    }
    public String mostrarInformacoes(){
        String informacao = "Informações: \n" + 
        "ID do usuário: " + this.id_usuario + "\n" +
        "ID do perfil: " + this.id + "\n" +
        "Nome: " + this.nome + "\n" +
        "Foto: " + this.foto;
        return informacao;
    }
}