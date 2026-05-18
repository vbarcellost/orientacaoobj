package orientacaoobj;

public class Main {

    public static void main(String[] args) {

        PessoaFisica pf = new PessoaFisica(
                "Ana",
                "(21)99999-9999",
                "123.456.789-00",
                "10/05/2000"
        );

        PessoaJuridica pj = new PessoaJuridica(
                "Tech Solutions",
                "(11)98888-8888",
                "12.345.678/0001-99",
                "Tech Solutions LTDA"
        );

        pf.exibirDados();

        System.out.println("----------------");

        pj.exibirDados();
    }
}
