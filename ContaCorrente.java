package PrimeiroProjeto; // Ajuste para o nome do seu pacote

// A palavra 'extends' diz: A ContaCorrente É UMA Conta e herda tudo dela!
public class ContaCorrente extends Conta {

    // O Construtor: Ele precisa pedir os dados e mandar para a classe pai (Conta) resolver
    public ContaCorrente(String titular, int numeroConta) {
        super(titular, numeroConta); // O 'super' chama o construtor da classe Conta
    }

    // A MÁGICA: Vamos SOBRESCREVER o método sacar da classe pai
    @Override
    public void sacar(double valor) {
        double valorComTaxa = valor + 5.00; // O banco cobra R$ 5,00 de taxa!
        
        // Verificamos se tem dinheiro para o saque + a taxa
        if (valor > 0 && this.getSaldo() >= valorComTaxa) {
            // Como o saldo é 'private' na classe pai, não podemos fazer this.saldo direto.
            // Precisamos usar um truque: vamos chamar o depositar com valor negativo? Não!
            // Para manter o encapsulamento perfeito, na classe Conta precisaríamos que o saldo fosse 'protected' ou ter um método específico.
            // Mas como bons arquitetos, vamos chamar o método sacar da CLASSE PAI usando o 'super'!
            
            super.sacar(valorComTaxa); // Mandamos o pai sacar o valor com a taxa embutida!
            System.out.println("Aviso: Taxa de R$ 5,00 cobrada no saque da Conta Corrente.");
        } else {
            System.out.println("Saque negado na Conta Corrente: Saldo insuficiente para cobrir o valor + taxa de R$ 5,00.");
        }
    }
}