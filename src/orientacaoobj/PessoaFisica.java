package orientacaoobj;

class PessoaFisica extends Pessoa {

    private String cpf;
    private String dataNascimento;

    public PessoaFisica(String nome, String telefone, String cpf, String dataNascimento) {
        super(nome, telefone);
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
    }

    @Override
    public void exibirDados() {
        System.out.println("Pessoa Física");
        System.out.println("Nome: " + nome);
        System.out.println("Telefone: " + telefone);
        System.out.println("CPF: " + cpf);
        System.out.println("Data de Nascimento: " + dataNascimento);
    }
}