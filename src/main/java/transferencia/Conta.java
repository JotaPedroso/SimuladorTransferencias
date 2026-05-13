package transferencia;

public class Conta {
    private String agencia;
    private String num_conta;
    private double saldo;
    private Cliente proprietario;


    public Conta(String agencia, String num_conta, double saldo, Cliente proprietario) {
        this.agencia = agencia;
        this.num_conta = num_conta;
        this.saldo = saldo;
        this.proprietario = proprietario;
    }

    public String getAgencia() {
        return agencia;
    }

    public String getNum_conta() {
        return num_conta;
    }

    public double getSaldo() {
        return saldo;
    }

    public Cliente getProprietario() {
        return proprietario;
    }

    public void RealizarDeposito(double valor){
        saldo += valor;
    }

    public boolean RealizarSaque(double valor){
        if (valor > saldo){
            return false;
        }else{
            saldo -= valor;
            return true;
        }
    }

    public boolean RealizarTransferencia(double valor, Conta destino){
        if(RealizarSaque(valor)){
            destino.RealizarDeposito(valor);
            return true;
        }
        return false;
    }

}


