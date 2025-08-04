public class PessoaFisica extends Pessoa{
    String cpf;

    public PessoaFisica(String nome, String uf, String cpf) {
        super(nome, uf);
        this.cpf = cpf;
    }
}
