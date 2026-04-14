package PrimeiroProjeto;


public interface MeioPagamento {
    
 
    boolean processarPagamento(double valor);
    
    
    String emitirRecibo();
}
