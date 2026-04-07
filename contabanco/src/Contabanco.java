public class Contabanco {
    private String nome;
    private String agencia;
    private String conta;
    private double saldo;

    public Contabanco(String nome, String agencia, String conta, double saldo) {
        this.nome = nome;
        this.agencia = agencia;
        this.conta = conta;
        this.saldo = saldo;
    }

    public  void  sacar(double valorSaque) { // void faz ação, atualiza, diminui e aumenta, seria o equivalente ao contrario do return, então não são usados juntos
        if (valorSaque <=saldo) { // usar o return quando você só quer retornar algum valor
        saldo = saldo - valorSaque;
        } else {
            System.out.println("Saldo insuficiente");
        }
}
    public  void depositar(double valorDeposito) { // aqui sem return pq quero atualiar um valor
         saldo = saldo + valorDeposito;

    }
    public double getSaldo() { // usando retorn para so retornar valor, return ligado ao double
        return saldo;
    }


    public String getConta() {
        return conta;
    }
    public String getAgencia() {
        return agencia;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    public void setAgencia(String agencia) {
        this.agencia = agencia;
    }
    public void setConta(String conta) {
        this.conta = conta;

    }
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public String getNome() {
        return nome;

    }




}