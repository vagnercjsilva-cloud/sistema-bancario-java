package PrimeiroProjeto;

public class ContaPoupanca extends Conta {

    // O Construtor
    public ContaPoupanca(String titular, int numeroConta) {
        super(titular, numeroConta);
    }

    // Poupança
    public void renderJuros() {
        double rendimento = this.getSaldo() * 0.05; // Rende 5% sobre o saldo atual
        
        if (rendimento > 0) {
            this.depositar(rendimento); // método depositar que herdamos para colocar o dinheiro do rendimento!
            System.out.println("Rendimento de R$ " + rendimento + " aplicado na Poupança!");
        } else {
            System.out.println("A Poupança está zerada, não há rendimento.");
        }
    }
}
