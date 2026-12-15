public class Usuario {
    private String email;
    private String nome;
    private String senha;
    public Usuario(){
        
    }
    public Usuario(String email, String nome, String senha){
        this.email = email;
        this.nome = nome;
        this.senha = senha;
    }
    public String getEmail(){
        return this.email;
    }
    public void setEmail(String email){
        this.email = email;
    }
    public String getSenha(){
        return this.senha;
    }
    public void setSenha(String senha){
        this.senha = senha;
    }
    public String getNome(){
        return this.nome;
    }
    public void setNome(String nome){
        this.nome = nome;
    }
    public String mostrarInformacoes(){
        String informacao = "Informações: \n" + 
        "Nome: " + this.nome + "\n" +
        "Email: " + this.email + "\n" +
        "Senha: " + this.senha;
        return informacao;
    }
}
