package PrimeiroProjeto; // Coloque o nome do seu pacote aqui se precisar

public class Conta {

    // 1. ENCAPSULAMENTO (Perfeito, você acertou essa parte!)
    private String titular;
    private int numeroConta;
    private double saldo;

    // 2. CONSTRUTOR (A Certidão de Nascimento)
    // - Nome idêntico ao da classe
    // - Não pede o saldo inicial, pois toda conta nasce zerada
    public Conta(String titular, int numeroConta) {
        this.titular = titular;
        this.numeroConta = numeroConta;
        this.saldo = 0.0; // Começa zerado
    }

    // 3. GETTERS (Porteiros apenas para leitura)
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
    // A MÁGICA: O banco não pede um PIX ou Cartão. Ele pede QUALQUER COISA que assine o contrato "MeioPagamento"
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