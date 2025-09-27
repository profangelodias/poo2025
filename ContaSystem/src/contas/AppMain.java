package contas;

public class AppMain {
    public static void main(String[] args) {

        Conta conta01 = new Conta();
        Conta conta02 = new Conta();

        conta01.nome = "Anjinho";
        conta01.numero = 01;
        conta01.limite = 100000;
        conta01.saldo = 10000;
        //Impressão valor por valor
//        System.out.println(conta01.nome);
//        System.out.println(conta01.numero);
//        System.out.println(conta01.limite);
//        System.out.println(conta01.saldo);
        System.out.println("---------------------");
        //Impressão via toString
        System.out.println("Conta 01 = " + conta01);
        System.out.println("---------------------");
        conta02.nome = "Anjo Segundo";
        conta02.numero = 02;
        conta02.limite = 200000;
        conta02.saldo = 20000;
        //Impressão valor por valor
//        System.out.println(conta02.nome);
//        System.out.println(conta02.numero);
//        System.out.println(conta02.limite);
//        System.out.println(conta02.saldo);
        System.out.println("---------------------");
        //Impressão via toString
        System.out.println("Conta 02 = " + conta02);
        System.out.println("---------------------");

    }
}
