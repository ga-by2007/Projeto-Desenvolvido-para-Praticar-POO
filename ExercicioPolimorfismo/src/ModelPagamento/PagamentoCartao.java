package ModelPagamento;

public class PagamentoCartao extends Pagamento{
    private int quantidadeParcelas;

    public PagamentoCartao(String descricao,
                           double valor,
                           int quantidadeParcelas) {

        super(descricao, valor);

        setQuantidadeParcelas(quantidadeParcelas);
    }

    public int getQuantidadeParcelas(){
        return quantidadeParcelas;
    }

    public void setQuantidadeParcelas(int quantidadeParcelas){
        if (quantidadeParcelas >0){
            this.quantidadeParcelas = quantidadeParcelas;
        }
    }

    @Override
    public double calcularPagamentoFinal(){

        return getValor() +
                (getValor() * 0.02 * quantidadeParcelas);
    }

    @Override
    public String mostrarDados(){
        return super.mostrarDados()+
                "| Parcelas: " + quantidadeParcelas;
        }
}
