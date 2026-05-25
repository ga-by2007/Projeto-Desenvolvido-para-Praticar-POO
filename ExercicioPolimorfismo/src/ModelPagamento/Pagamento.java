package ModelPagamento;

public class Pagamento {
    private String descricao;
    private double valor;

    public Pagamento (String descricao, double valor){
        this.descricao = descricao;
        setValor(valor);
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao){
        this.descricao = descricao;
    }

    public double getValor(){
        return valor;
    }

    public void setValor(double valor){

        if (valor >= 0){
            this.valor =  valor;
        }
    }

    public double calcularPagamentoFinal(){
        return valor;
    }

    public String mostrarDados(){

        return "Descrição: " +descricao+
                "| Valor Final: " + calcularPagamentoFinal();
    }
}
