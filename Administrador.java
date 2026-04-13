package PrimeiroProjeto;

// A palavra 'extends' significa que o Administrador HERDA tudo do Usuario
public class Administrador extends Usuario {

    // Adicionamos um "superpoder" que só o Admin tem
    private String chaveDeSeguranca;

    // O Construtor do Admin
    public Administrador(String nomeInicial, int idadeInicial, String objetivoInicial, String chave) {
        // O 'super' manda o nome, idade e objetivo lá para a classe pai (Usuario) resolver!
        super(nomeInicial, idadeInicial, objetivoInicial);
        this.chaveDeSeguranca = chave;
    }

    // Porteiro exclusivo do Admin
    public String getChaveDeSeguranca() {
        return this.chaveDeSeguranca;
    }
}