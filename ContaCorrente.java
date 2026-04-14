package PrimeiroProjeto; 

// A palavra 'extends' diz: A ContaCorrente É UMA Conta e herda tudo dela!
public class ContaCorrente extends Conta {

   
    public ContaCorrente(String titular, int numeroConta) {
        super(titular, numeroConta); // O 'super' chama o construtor da classe Conta
    }

    
    @Override
    public void sacar(double valor) {
        double valorComTaxa = valor + 5.00; // O banco cobra R$ 5,00 de taxa!
        
        // Verificamos se tem dinheiro para o saque + a taxa
        if (valor > 0 && this.getSaldo() >= valorComTaxa) {
            
            
            super.sacar(valorComTaxa); // Mandamos o pai sacar o valor com a taxa embutida!
            System.out.println("Aviso: Taxa de R$ 5,00 cobrada no saque da Conta Corrente.");
        } else {
            System.out.println("Saque negado na Conta Corrente: Saldo insuficiente para cobrir o valor + taxa de R$ 5,00.");
        }
    }
}
