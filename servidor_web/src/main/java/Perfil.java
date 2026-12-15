public class Perfil {
    private int idUsuario;
    private int idPerfil;
    private String nome;
    private String foto;
    public Perfil(){
        
    }
    public Perfil(int idUsuario, int idPerfil, String nome, String foto){
        this.idUsuario = idUsuario;
        this.idPerfil = idPerfil;
        this.nome = nome;
        this.foto = foto;
    }
    public int getIdUsuario(){
        return this.idUsuario;
    }
    public void setIdUsuario(int idUsuario){
        this.idUsuario = idUsuario;
    }
    public int getIdPerfil(){
        return this.idPerfil;
    }
    public void setIdPerfil(int idPerfil){
        this.idPerfil = idPerfil;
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
        "ID do usuário: " + this.idUsuario + "\n" +
        "ID do perfil: " + this.idPerfil + "\n" +
        "Nome: " + this.nome + "\n" +
        "Foto: " + this.foto;
        return informacao;
    }
}