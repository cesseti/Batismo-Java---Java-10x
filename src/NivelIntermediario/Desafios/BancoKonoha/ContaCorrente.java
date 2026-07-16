package NivelIntermediario.Desafios.BancoKonoha;

public class ContaCorrente extends ContaBancaria{

    public ContaCorrente(double saldo, TipoConta tipoConta) {
        super(saldo, tipoConta);
    }

    @Override
    public void consultarSaldo() {
        System.out.println("Saldo atual na conta corrente: " + saldo);
    }

    @Override
    public void depositar(double valor) {
        saldo += valor;
        System.out.println("Saldo adicionado a conta com sucessso!");
    }

    @Override
    public void transferencia(ContaBancaria conta, double valor) {
        saldo -= valor;
        System.out.println("Valor transferido com sucesso para a conta poupança");
        conta.depositar(valor);
        conta.consultarSaldo();
    }
}
