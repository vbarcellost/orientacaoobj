package orientacaoobj;

public class PessoaJuridica extends Pessoa {

    private String cnpj;
    private String razaoSocial;

    public PessoaJuridica(String nome, String telefone, String cnpj, String razaoSocial) {
        super(nome, telefone);
        this.cnpj = cnpj;
        this.razaoSocial = razaoSocial;
    }

    @Override
    public void exibirDados() {
        System.out.println("Pessoa Jurídica");
        System.out.println("Nome Fantasia: " + nome);
        System.out.println("Telefone: " + telefone);
        System.out.println("CNPJ: " + cnpj);
        System.out.println("Razão Social: " + razaoSocial);
    }
}
