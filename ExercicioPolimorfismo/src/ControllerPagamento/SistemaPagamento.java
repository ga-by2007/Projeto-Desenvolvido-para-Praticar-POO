package ControllerPagamento;

import ModelPagamento.Pagamento;

import java.util.ArrayList;

public class SistemaPagamento {

    private ArrayList <Pagamento> pagamentos;

    public SistemaPagamento(){

        pagamentos = new ArrayList<>();
    }

    public void adicionarPagamentos(Pagamento p){
        pagamentos.add(p);
    }

    public void listarPagamentos(){
        if (pagamentos.isEmpty()) {
            System.out.println("Nenhum pagamento cadastrado");
        }else{
            for (Pagamento p: pagamentos){
                System.out.println(p.mostrarDados());
            }
        }
    }


    public double calcularTotalArrecadado() {
        double total = 0;
        for (Pagamento p: pagamentos){
            total += p.calcularPagamentoFinal();
        }
        return total;
    }

    public void listarAcimadoValor(double valor){
        boolean encontrou = false;

        for (Pagamento p: pagamentos){
            if (p.calcularPagamentoFinal() > valor){
                System.out.println(p.mostrarDados());

                encontrou = true;
            }
        }

        if (!encontrou){
            System.out.println("Nenhum pagamento encontrado");
        }
    }
}
