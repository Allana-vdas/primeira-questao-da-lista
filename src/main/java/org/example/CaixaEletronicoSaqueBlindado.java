package org.example;

//essa classe é pra entregar o dinheiro, cuidar do saque
public class CaixaEletronicoSaqueBlindado {
    private int cedula_de_10;

    public CaixaEletronicoSaqueBlindado(int cedula_de_10){
        this.cedula_de_10 = cedula_de_10;
    }

    //esse metodo vai receber a conta do cliente e o valor que ele quer sacar
    public void sacar_o_dinheiro(ContaDoBanco conta,int valor) throws SaldoInsuficiente, FaltaDeCedulas {
        if (conta.getSaldo_da_conta() < valor) { //vendo se o saldo da conta é menor que o valor que o usuario digitou
            //se o valor for maior que o saldo imprimi a mensagem
            throw new SaldoInsuficiente("não é possível realizar esse saque, porque o saldo está insuficiente");
        }
        //reservando o saldo tirando o dinheiro da conta mas ainsa não sacou
        conta.sacar_dinheiro(valor);

        try {
            int quantidade_de_cedulas = valor / 10; //calculando quantas notas de 10 pra precisar pra poder sacar

            if (cedula_de_10 < quantidade_de_cedulas){
                throw new FaltaDeCedulas("não foi possível sacar por falta de cedula");
            }
            cedula_de_10 -= quantidade_de_cedulas; //aqui remove as cedulas do caixa pra fazer o saque
            System.out.println("Seu saque deu certo, dinheiro retirado");
        } catch (FaltaDeCedulas e){ //se deu erro em falta de cedulas vem pra ca
            conta.depositar_dinheiro(valor);//aqui devolve o dinheiro que tirou
            throw e;
        }

}
}
