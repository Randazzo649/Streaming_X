public class Main{
    public static void main(String[] args){
        Usuario rob = new Usuario();
        rob.setEmail("roberto@gmail.com");
        rob.setSenha("123");
        rob.setNome("Roberto");
        System.out.println(rob.mostrarInformacoes());
        System.out.println(rob.email);

      
    }
}