package NivelIntermediario.Desafios.BancoKonoha;

public interface Conta {
    void consultarSaldo();
    void depositar(double valor);
    void transferencia(ContaBancaria conta, double valor);
}
