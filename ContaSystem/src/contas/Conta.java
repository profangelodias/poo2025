package contas;

public class Conta {
    int numero;
    String nome;
    double saldo;
    double limite;

    void sacar(double quantidade) {
        double novoSaldo = this.saldo - quantidade;
        this.saldo = novoSaldo;
    }

    @Override
    public String toString() {
        return "Conta {\n" +
                "  Número : " + numero + "\n" +
                "  Nome   : " + nome + "\n" +
                "  Saldo  : " + saldo + "\n" +
                "  Limite : " + limite + "\n" +
                "}\nSomos felizes!";
    }

}
//Façam um saque e cada uma das contas, e imprima
// o novo saldo (apenas) de cada uma delas
//Criem o depositar e utilize m cada uma das contas,
// e imprima o novo saldo (apenas) de cada uma delas