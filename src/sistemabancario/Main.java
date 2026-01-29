package sistemabancario;

public class Main {

    static final double PI = 3.14;

    public static void main(String[] args) {
        ValidadorCPF.validar("012345689");

        Cliente fulano = new Cliente(  "01234567890", "Fulano");

        Cliente.quantidadeClientes = 1;

        Conta contaFulano = new Conta(fulano, 1000, 50);

        System.out.println("Saldo da conta fulano: " + contaFulano.getSaldo());

        Banco sistemaBancario = new Banco();

        System.out.println("Saldo antes do depósito:");
        contaFulano.imprimirSaldo();

        System.out.println("Depositando 100 reais");
        sistemaBancario.depositar(contaFulano, 100d);

        System.out.println("Saldo depois do depósito:");
        contaFulano.imprimirSaldo();

        System.out.println("Sacando o valor de 30 reais");
        sistemaBancario.sacar(contaFulano, 30d);

        contaFulano.imprimirSaldo();

        System.out.println("Sacando o valor de 200 reais");
        sistemaBancario.sacar(contaFulano, 200d);

        contaFulano.imprimirSaldo();

        Cliente cicrano = new Cliente();
        cicrano.setNome("9876543210");
        cicrano.setCpf("9876543210");

        Conta contaCicrano = new Conta(cicrano, 2000, 0);
        contaCicrano.setTitular(cicrano);
        contaCicrano.setNumero(2000);
        System.out.println("Adicionando saldo negativo na conta");
        contaCicrano.setSaldo(-50);

        System.out.println("Transferindo 120 reais para o cicrano:");
        sistemaBancario.transferir(contaFulano, contaCicrano, 120d);

        contaFulano.imprimirSaldo();
        contaCicrano.imprimirSaldo();

        System.out.println("Quantidade Clientes: " + Cliente.quantidadeClientes);
    }

}

