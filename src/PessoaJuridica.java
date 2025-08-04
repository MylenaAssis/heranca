public class PessoaJuridica extends Pessoa{
    String cnpj;

    public PessoaJuridica(String nome, String uf, String cnpj) {
        super(nome, uf);
        this.cnpj = cnpj;
    }
}
