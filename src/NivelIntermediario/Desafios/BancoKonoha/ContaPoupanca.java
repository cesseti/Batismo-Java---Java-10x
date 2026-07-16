package NivelIntermediario.Desafios.BancoKonoha;

public class ContaPoupanca extends ContaBancaria{
    public ContaPoupanca(double saldo, TipoConta tipoConta) {
        super(saldo, tipoConta);
    }

    @Override
    public void consultarSaldo() {
        System.out.println("Saldo atual na conta poupança: " + saldo);
    }

    @Override
    public void depositar(double valor) {
        double valorLiquido = valor - (valor * 0.01);
        saldo += valorLiquido;
        System.out.println("Deposito efetuado com sucesso a uma taxa de 1%");
    }

    @Override
    public void transferencia(ContaBancaria conta, double valor) {
        saldo -= valor;
        System.out.println("Valor transferido com sucesso para a conta corrente");
        conta.depositar(valor);
        conta.consultarSaldo();
    }
}
