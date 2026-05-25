import ControllerPagamento.SistemaPagamento;
import ModelPagamento.PagamentoBoleto;
import ModelPagamento.PagamentoPix;
import ViewPagamento.PagamentoView;

public class MainPagamento {
    public static void main(String[] args) {
        SistemaPagamento controller = new SistemaPagamento();

        PagamentoView view = new PagamentoView();

        int op;

        do {
            op = view.mostrarMenu();
            switch (op) {
                case 1:
                    String descCartao = view.lerTexto("Descrição: ");
                    double valorCartao = view.lerDouble("Valor: ");
                    int parcelas = view.lerInt ("Taxa Cartão: ");

                    PagamentoBoleto pc = new PagamentoBoleto(descCartao, valorCartao, parcelas);
                    controller.adicionarPagamentos(pc);
                    view.mostrarMensagem("Pagamento no cartão cadastrado!");

                    break;

                case 2:
                    String descPix = view.lerTexto("Descrição: ");
                    double valorPix = view.lerDouble("Valor: ");
                    double valorDesconto = view.lerDouble("Desconto(%): ");

                    PagamentoPix pp = new PagamentoPix(descPix, valorPix, valorDesconto);
                    controller.adicionarPagamentos(pp);
                    view.mostrarMensagem("Pagamento no Pix cadastrado!");

                    break;

                case 3:
                    String descBoleto = view.lerTexto("Descrição: ");
                    double valorBoleto = view.lerDouble("Valor: ");
                    double taxaBoleto = view.lerDouble("Taxa Boleto: ");

                    PagamentoBoleto pb = new PagamentoBoleto(descBoleto, valorBoleto, taxaBoleto);
                    controller.adicionarPagamentos(pb);
                    view.mostrarMensagem("Pagamento no Boleto cadastrado!");

                    break;

                case 4:
                    controller.listarPagamentos();

                    break;

                case 5:
                    double total = controller.calcularTotalArrecadado();

                    break;

                case 6:
                    double valorBusca = view.lerDouble("Valor mínimo: ");
                    controller.listarAcimadoValor(valorBusca);

                    break;

                case 0:
                    view.mostrarMensagem("Encerrando sistema...");

                    break;

                default:
                    view.mostrarMensagem("Opção Inválida");
            }

        } while (op != 0);
    }
}
