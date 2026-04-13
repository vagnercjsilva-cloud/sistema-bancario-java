package PrimeiroProjeto;

// O Pix assina o contrato MeioPagamento
public class Pix implements MeioPagamento {

    private String chavePixDestino;

    public Pix(String chave) {
        this.chavePixDestino = chave;
    }

    // OBRIGATÓRIO: O Pix tem que cumprir a regra do contrato
    @Override
    public boolean processarPagamento(double valor) {
        System.out.println("⏳ Conectando ao Banco Central...");
        System.out.println("💸 Transferindo R$ " + valor + " via PIX para a chave: " + this.chavePixDestino);
        return true; // Pagamento aprovado na hora!
    }

    // OBRIGATÓRIO: O Pix tem que cumprir a regra do contrato
    @Override
    public String emitirRecibo() {
        return "RECIBO PIX - Transação concluída com sucesso.";
    }
}