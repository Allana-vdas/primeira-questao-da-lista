package org.example;

//essa classe é pra cuidar do dinheiro do banco
public class ContaDoBanco {
    private double saldo_da_conta;

    //construtor
    public ContaDoBanco(double saldo_da_conta){
        this.saldo_da_conta = saldo_da_conta;
    }

    //get pra ver o saldo e não precisa de set pq não vai alterar/mexer no saldo da conta
    public double getSaldo_da_conta(){
        return saldo_da_conta;
    }

    //metodo pra sacar o dinheiro, e recebe como parametro o valor que deseja sacar
    //esse metodo so é pra diminuir o valor
    public void sacar_dinheiro(double valor_do_saque){
        saldo_da_conta -= valor_do_saque; //diminui o saldo de acordo com o valor que vai sacar
    }

    //metodo pra depositar, recebe como parametro o valor que vai depositar
    public void depositar_dinheiro(double valor_do_deposito){
        saldo_da_conta += valor_do_deposito; //aumenta o saldo com o valor que o usuario digitar pra depositar

    }
}
