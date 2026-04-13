package PrimeiroProjeto; 

public class Usuario {
    
    // 1. Variáveis trancadas (Encapsulamento)
    private String nome;
    private int idade;
    private String objetivo;

    // ==========================================
    // 2. O CONSTRUTOR (A MÁGICA ACONTECE AQUI)
    // Ele tem exatamente o mesmo nome da Classe!
    // ==========================================
    public Usuario(String nomeInicial, int idadeInicial, String objetivoInicial) {
        this.nome = nomeInicial;
        this.idade = idadeInicial;
        this.objetivo = objetivoInicial;
    }

    // 3. Porteiros para a IDADE
    public void setIdade(int novaIdade) {
        this.idade = novaIdade;
    }
    public int getIdade() {
        return this.idade;
    }

    // 4. Porteiros para o NOME
    public void setNome(String novoNome) {
        this.nome = novoNome;
    }
    public String getNome() {
        return this.nome;
    }

    // 5. Porteiros para o OBJETIVO
    public void setObjetivo(String novoObjetivo) {
        this.objetivo = novoObjetivo;
    }
    public String getObjetivo() {
        return this.objetivo;
    }
    
    // Método que aplica a Regra de Negócio
    public boolean verificarMaioridade() {
        if (this.idade >= 18) {
            return true;  // É maior de idade
        } else {
            return false; // É menor de idade
        }
    }
}