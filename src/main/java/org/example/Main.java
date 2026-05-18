package org.example;

public class Main {
    public static void main(String[] args) {
        ContaDoBanco conta = new ContaDoBanco(100);
        CaixaEletronicoSaqueBlindado caixa = new CaixaEletronicoSaqueBlindado(5);//tem só 5 notas de 10 reais

        try {
            caixa.sacar_o_dinheiro(conta,80);
            System.out.println("Seu saldo final após saque é de: " + conta.getSaldo_da_conta());
        } catch (SaldoInsuficiente | FaltaDeCedulas e){
            System.out.println("Erro pois, " + e.getMessage());
            System.out.println("Seu saldo após erro é de: " + conta.getSaldo_da_conta());
        }
    }
}