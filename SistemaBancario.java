package PrimeiroProjeto;

import java.util.InputMismatchException;
import java.util.Scanner;

public class SistemaBancario {

    public static void main(String[] args) {
        
        Scanner terminal = new Scanner(System.in);
        ContaCorrente minhaConta = new ContaCorrente("Vagner Carriel", 1001);
        
        System.out.println("💰 BEM-VINDO AO CAIXA ELETRÔNICO DO VAGNER 💰");
        System.out.println("Olá, " + minhaConta.getTitular() + "!");
        
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n==================================");
            System.out.println("1 - Ver Saldo");
            System.out.println("2 - Depositar");
            System.out.println("3 - Sacar");
            System.out.println("4 - Pagar Boleto via PIX"); // <-- NOVA OPÇÃO AQUI!
            System.out.println("0 - Sair do Sistema");
            System.out.println("==================================");
            System.out.print("Escolha uma opção: ");
            
            try {
                opcao = terminal.nextInt(); 

                if (opcao == 1) {
                    System.out.println(">> Seu saldo atual é: R$ " + minhaConta.getSaldo());
                    
                } else if (opcao == 2) {
                    System.out.print(">> Digite o valor para depósito: R$ ");
                    double valorDeposito = terminal.nextDouble();
                    minhaConta.depositar(valorDeposito);
                    
                } else if (opcao == 3) {
                    System.out.print(">> Digite o valor para saque: R$ ");
                    double valorSaque = terminal.nextDouble();
                    minhaConta.sacar(valorSaque);
                    
                } else if (opcao == 4) { // <-- AQUI ESTÁ A LÓGICA DO DESAFIO!
                    
                    System.out.print(">> Digite o valor do boleto: R$ ");
                    double valorBoleto = terminal.nextDouble();
                    
                    // 1. Criamos a chave PIX (Ele assina o contrato MeioPagamento)
                    MeioPagamento meuPix = new Pix("vagner.carriel@email.com");
                    
                    // 2. Mandamos a conta pagar o boleto usando o PIX!
                    minhaConta.pagarBoleto(valorBoleto, meuPix);
                    
                } else if (opcao == 0) {
                    System.out.println(">> Encerrando o sistema... Obrigado por usar o Banco do Vagner!");
                    
                } else {
                    System.out.println(">> Opção inválida! Digite um número entre 0 e 4.");
                }
                
            } catch (InputMismatchException erro) {
                System.out.println("❌ ERRO GRAVE: Você digitou letras ou caracteres especiais. Por favor, use apenas números!");
                terminal.nextLine(); 
            }
        }
        
        terminal.close(); 
    }
}