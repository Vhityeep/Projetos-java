import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String nome = "Vanderson";
        String conta = "Corrente";
        double saldo = 2500.00;
        double op = 0;

        System.out.println("*********************");
        System.out.println("Dados Inicias do Cliente:");
        System.out.println("\nNome: "+nome);
        System.out.println("Tipo de conta: "+conta);
        System.out.println("Saldo: R$ "+saldo);
        System.out.println("\n*********************");
        System.out.println();

        String menu = """
                Operações:
                1- Consultar Saldo
                2- Receber Valor
                3- Transferir Valor
                4- Sair             
                """;
        Scanner operacao = new Scanner(System.in);

        while (op != 4) {
            System.out.println(menu);
            op = operacao.nextDouble();
            if (op == 1) {
                System.out.println("Saldo atual: " + saldo);
            } else if (op == 2) {
                System.out.print("Informe o valor a receber: ");
                double valor = operacao.nextDouble();
                saldo += valor;
                System.out.println("Saldo atualizado: R$ " + saldo);
            } else if (op == 3) {
                System.out.print("Informe o valor que deseja transferir: ");
                double valor = operacao.nextDouble();
                if (valor > saldo) {
                    System.out.println("Não há saldo suficiente para fazer essa transferência.");
                }else {
                    saldo -= valor;
                    System.out.println("Saldo atualizado: R$ " + saldo);
                }
            }else if (op !=4 ) {
                System.out.println("Operação invalida");
            }
        }
    }
}