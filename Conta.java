package PrimeiroProjeto; 

public class Conta {

    // ENCAPSULAMENTO
    private String titular;
    private int numeroConta;
    private double saldo;

 
    public Conta(String titular, int numeroConta) {
        this.titular = titular;
        this.numeroConta = numeroConta;
        this.saldo = 0.0; // Começa zerado
    }
   public String getTitular() {
        return this.titular;
    }

    public int getNumeroConta() {
        return this.numeroConta;
    }

    public double getSaldo() {
        return this.saldo;
    }

    // 4. REGRA DE NEGÓCIO: Depositar
    public void depositar(double valor) {
        // Verifica se a nota de dinheiro que o cliente entregou é maior que zero
        if (valor > 0) {
            this.saldo = this.saldo + valor; // É aqui que o dinheiro entra na conta!
            System.out.println("Depósito de R$ " + valor + " realizado com sucesso!");
        } else {
            System.out.println("Valor inválido para depósito.");
        }
    }

    // 5. REGRA DE NEGÓCIO: Sacar
    public void sacar(double valor) {
        // Verifica duas coisas: se o valor é válido E se tem dinheiro na conta
        if (valor > 0 && this.saldo >= valor) {
            this.saldo = this.saldo - valor; // É aqui que o dinheiro sai da conta!
            System.out.println("Saque de R$ " + valor + " realizado com sucesso!");
        } else {
            System.out.println("Saque negado: Saldo insuficiente ou valor inválido!");
        }
    }
    // meio de pagamento
    public void pagarBoleto(double valorBoleto, MeioPagamento formaDePagamento) {
        
        if (this.saldo >= valorBoleto) {
            
            // O Banco manda processar, sem saber se é PIX ou Cartão!
            boolean aprovado = formaDePagamento.processarPagamento(valorBoleto);
            
            if (aprovado) {
                this.saldo = this.saldo - valorBoleto; // Desconta do saldo
                System.out.println("✅ Boleto pago! " + formaDePagamento.emitirRecibo());
            }
            
        } else {
            System.out.println("❌ Pagamento negado: Saldo insuficiente para pagar o boleto.");
        }
    }
    
}
