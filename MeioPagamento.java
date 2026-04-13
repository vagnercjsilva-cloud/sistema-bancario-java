package PrimeiroProjeto;

// Isso é um contrato! Não tem código aqui dentro, apenas a REGRA.
public interface MeioPagamento {
    
    // Quem assinar esse contrato é OBRIGADO a ter esse método:
    boolean processarPagamento(double valor);
    
    // Quem assinar esse contrato é OBRIGADO a ter esse método:
    String emitirRecibo();
}