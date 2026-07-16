package NivelIntermediario.Desafios.BancoKonoha;

public class Main {
    public static void main(String[] args) {
        ContaCorrente contaCorrente = new ContaCorrente(500, TipoConta.CONTA_CORRENTE);
        ContaPoupanca contaPoupanca = new ContaPoupanca(800, TipoConta.CONTA_POUPANCA);

        System.out.println("----Conta CORRENTE----");
        contaCorrente.consultarSaldo();
        contaCorrente.depositar(55);
        contaCorrente.consultarSaldo();

        System.out.println("----Conta POUPANÇA----");
        contaPoupanca.consultarSaldo();
        contaPoupanca.depositar(200);
        contaPoupanca.consultarSaldo();

        System.out.println("----Tranferencias ocorrendo----");
        //contaCorrente.transferencia(contaPoupanca, 10);
        //contaCorrente.consultarSaldo();
        contaPoupanca.transferencia(contaCorrente, 100);
        contaPoupanca.consultarSaldo();
    }
}
