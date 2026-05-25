package ModelPagamento;

public class PagamentoPix extends Pagamento {
    private double percentualDesconto;

    public PagamentoPix (String descricao, double valor, double percentualDesconto ){
        super (descricao, valor);

        setPercetualDesconto(percentualDesconto);
    }

    public double getPercentualDesconto(){
        return percentualDesconto;
    }

    public void setPercetualDesconto(double percentualDesconto){
        if (percentualDesconto >= 0){
            this.percentualDesconto = percentualDesconto;
        }
    }

    @Override
    public double calcularPagamentoFinal(){
        return getValor() - (getValor() * percentualDesconto /100);
    }

    @Override
    public String mostrarDados(){
        return super.mostrarDados()+
                "| Desconto: " + percentualDesconto;
    }
}
