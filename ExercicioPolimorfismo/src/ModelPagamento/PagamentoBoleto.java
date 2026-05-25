package ModelPagamento;

public class PagamentoBoleto extends Pagamento {

    private double taxaBoleto;

    public PagamentoBoleto(String descricao,
                           double valor,
                           double taxaBoleto) {

        super(descricao, valor);

        setTaxaBoleto(taxaBoleto);
    }

    public double getTaxaBoleto() {
        return taxaBoleto;
    }

    public void setTaxaBoleto(double taxaBoleto) {

        if (taxaBoleto >= 0) {
            this.taxaBoleto = taxaBoleto;
        }
    }

    @Override
    public double calcularPagamentoFinal() {

        return getValor() + taxaBoleto;
    }

    @Override
    public String mostrarDados() {

        return super.mostrarDados() +
                " | Taxa boleto: " +
                taxaBoleto;
    }
}