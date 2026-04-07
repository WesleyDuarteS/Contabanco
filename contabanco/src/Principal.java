import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        List<Contabanco> contabanco = new ArrayList<>();
        Scanner leia =  new Scanner(System.in);
        int menu = 0;

        while(menu !=8){
            System.out.println("Menu do Banco ADS");
            System.out.println("1. Cadastrar correntista");
            System.out.println("2. Listar os clientes");
            System.out.println("3. Excluir cliente");
            System.out.println("4. Atualizar dados do cliente");
            System.out.println("5. Depositar");
            System.out.println("6. Sacar");
            System.out.println("7. Verificar Saldo");
            System.out.println("0. Sair");
            menu = leia.nextInt();
            leia.nextLine();
            switch(menu){
                case 1:{
                    System.out.println("Digite o nome do cliente: ");
                    String nome = leia.nextLine();


                    System.out.println("Digite o numero da agência: ");
                    String agencia = leia.nextLine();


                    System.out.println("Digite o numero da conta: ");
                    String conta = leia.nextLine();


                    System.out.println("Digite o saldo da conta: ");
                    double saldo = leia.nextDouble();
                    leia.nextLine();


                    Contabanco c = new Contabanco(nome, agencia, conta, saldo);
                    contabanco.add(c);



                    break;
                }

                case 2:{
                    if(contabanco.isEmpty()){
                    System.out.println("Nenhum cliente cadastrado.");
                } else {
                    System.out.println("Listando os clientes:");
                    for (Contabanco x : contabanco) {
                        System.out.println("nome: " + x.getNome());
                        System.out.println("agencia: " + x.getAgencia());
                        System.out.println("conta: " + x.getConta());
                        System.out.println("saldo: " + x.getSaldo());

                    }
                }
                    break;
                }

                case 3: {
                    if(contabanco.isEmpty()){
                        System.out.println("Nenhum cliente cadastrado.");
                    } else {
                        System.out.println("Digite o nome do cliente para remoção: ");
                        String nomeDigitado = leia.nextLine();
                        for (int i = 0; i < contabanco.size(); i++) {
                            if (nomeDigitado.equals(contabanco.get(i).getNome())) {
                                contabanco.remove(i);
                                System.out.println("Cliente removido com sucesso!");
                            }


                        }
                    }
                    break;
                }

                case 4:{if(contabanco.isEmpty()){
                    System.out.println("Nenhum cliente cadastrado.");
                } else{
                    System.out.println("Digite o nome do cliente para atualizar os dados cadastrais: ");
                    String nomeDigitado = leia.nextLine();
                    for (int i = 0; i < contabanco.size(); i++) {
                        if (nomeDigitado.equals(contabanco.get(i).getNome())) {
                            System.out.println("Digite o novo nome para atualizar: ");
                            String nomeAtualizarRemover = leia.nextLine();

                            System.out.println("Digite o numero da agência para atualizar: ");
                            String agenciaAtualizar = leia.nextLine();

                            System.out.println("Digite o numero da conta para atualizar: ");
                            String contaAtualizar = leia.nextLine();


                            System.out.println("Digite o saldo da conta para atualizar: ");
                            double saldoAtualizar = leia.nextDouble();
                            leia.nextLine();

                            contabanco.get(i).setNome(nomeAtualizarRemover);
                            contabanco.get(i).setAgencia(agenciaAtualizar);
                            contabanco.get(i).setConta(contaAtualizar);
                            contabanco.get(i).setSaldo(saldoAtualizar);


                            System.out.println("Conta atualizada com sucesso!");


                        } else {
                            System.out.println("Nenhum cliente cadastrado com este nome!");
                        }
                    }
                }
                    break;
                }


                case 5:{
                    if(contabanco.isEmpty()){
                    System.out.println("Nenhum cliente cadastrado.");
                } else {
                    System.out.println("Digite o nome do cliente para realizar o deposito: ");
                    String nomeDigitado = leia.nextLine();
                    for (int i = 0; i < contabanco.size(); i++) {
                        if (nomeDigitado.equals(contabanco.get(i).getNome())) {
                            System.out.println("Digite o valor do deposito: ");
                            double valorDeposito = leia.nextDouble();
                            if (valorDeposito > 0) {
                                contabanco.get(i).depositar(valorDeposito);
                                System.out.println("Deposito realizado com sucesso!");
                                System.out.println("Saldo atual: " + contabanco.get(i).getSaldo());

                                continue;
                            } else {
                                System.out.println("Valor inválido, digite um valor maior que 0.");
                                continue;
                            }
                        }

                    }
                }

                    break;

                }

                case 6:{
                    System.out.println("Digite o nome do cliente para sacar: ");
                    String nomeDigitado = leia.nextLine();
                    for (int i = 0; i < contabanco.size(); i++) {
                        if (nomeDigitado.equals(contabanco.get(i).getNome())) {
                            System.out.println("Digite o valor do saque: ");
                            double valorSaque = leia.nextDouble();
                            if (valorSaque > 0 && valorSaque <= contabanco.get(i).getSaldo()) {
                                contabanco.get(i).sacar(valorSaque);
                                System.out.println("Saque realizado com sucesso!");
                                System.out.println("Saldo atual: " + contabanco.get(i).getSaldo());
                            } else{
                                System.out.println("Digite um valor de saque maior do que 0 e menor que o valor de saldo disponível!");
                            } break;

                        }
                    }


                    break;}


                case 7:{
                    if(contabanco.isEmpty()) {
                    System.out.println("Nenhum cliente cadastrado.");
                }
                else{
                    System.out.println("Digite o nome do cliente para ver o saldo: ");
                    String nomeDigitado = leia.nextLine();
                    for (int i = 0; i < contabanco.size(); i++) {
                        if (nomeDigitado.equals(contabanco.get(i).getNome())) {
                            System.out.println("saldo: " + contabanco.get(i).getSaldo());
                        } else {
                            System.out.println("Nenhum cliente cadastrado com este nome!");

                        }
                    }
                }
                    break;



                }




                default:
                    System.out.println("Digite uma opção de 1 a 7.");
            }

        }


    }
    public static Contabanco buscarCliente(List<Contabanco> contabanco,String nomeDigitado){
        for (int i = 0; i < contabanco.size(); i++) {
            if (nomeDigitado.equals(contabanco.get(i).getNome())){
                return contabanco.get(i);
            }
        }
        return null;

    }
}
