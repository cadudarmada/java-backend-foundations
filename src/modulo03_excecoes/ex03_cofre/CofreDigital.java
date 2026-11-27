package modulo03_excecoes.ex03_cofre;

public class CofreDigital {
    private String senhaCorreta;
    private String conteudoSecreto;

    private int tentativasErradas = 0;
    private boolean bloqueado = false;

    public int getTentativasErradas() {
        return tentativasErradas;
    }

    public CofreDigital(String senhaCorreta, String conteudoSecreto){
        if ((senhaCorreta == null) || senhaCorreta.trim().isEmpty()){
            throw new IllegalArgumentException("Não é possivel criar um cofre sem senha ou com a senha nula");
        }
        if ((conteudoSecreto == null) || conteudoSecreto.trim().isEmpty()){
            throw new IllegalArgumentException("Não é possivel criar um cofre sem conteudo ou com o conteudo nulo");
        }
        this.senhaCorreta = senhaCorreta;
        this.conteudoSecreto = conteudoSecreto;
    }

    public String abrir(String senhaDigitada){
        if (this.bloqueado){
            throw  new CofreBloqueadoException("O cofre está bloqueado entre em contato com o suporte.");
        }
        if (!this.senhaCorreta.equals(senhaDigitada)){
            tentativasErradas ++;
            if (tentativasErradas >= 3){
                this.bloqueado = true;
                throw new CofreBloqueadoException("Você errou sua senha 3 vezes, a partir de agora sua conta está bloqueada.");
            }
            throw new SenhaIncorretaException("Senha incorreta: " + getTentativasErradas() + "/3.");
        }
        this.tentativasErradas = 0;
        return this.conteudoSecreto;
    }
}
