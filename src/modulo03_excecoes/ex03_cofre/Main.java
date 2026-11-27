package modulo03_excecoes.ex03_cofre;

public class Main {
    public static void main(String[] args) {
        CofreDigital senhas = new CofreDigital("1234","Chave AWS: 123-qz3e");

        for (int i = 0; i < 5; i++){
            try {
                senhas.abrir("123");
            }catch (CofreBloqueadoException | SenhaIncorretaException e){
                System.out.println("Erro: " + e.getMessage());
            }
        }



    }
}
