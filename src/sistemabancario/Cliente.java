package sistemabancario;

public class Cliente {
    public static int quantidadeClientes;

    private String cpf;
    private String nome;

    Cliente() {
        incrementarClientes();
    }

    Cliente(String cpf, String nome) {
        this.cpf = cpf;
        this.nome = nome;
        incrementarClientes();
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getCpf() {
        return cpf;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public static void incrementarClientes() {
        Cliente.quantidadeClientes++;
    }
}
