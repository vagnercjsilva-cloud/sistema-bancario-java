package PrimeiroProjeto;


public class Administrador extends Usuario {

    
    private String chaveDeSeguranca;

   
    public Administrador(String nomeInicial, int idadeInicial, String objetivoInicial, String chave) {
   
        super(nomeInicial, idadeInicial, objetivoInicial);
        this.chaveDeSeguranca = chave;
    }


    public String getChaveDeSeguranca() {
        return this.chaveDeSeguranca;
    }
}
