package ViewPagamento;

import java.util.Scanner;

public class PagamentoView {

    private Scanner sc = new Scanner(System.in);

    public  int mostrarMenu(){
        System.out.println("\n ====MENU====");
        System.out.println("1 - Cartão");
        System.out.println("2 - Pix");
        System.out.println("3 - Boleto");
        System.out.println("4 - Listar");
        System.out.println("5 - Total Arrecadado");
        System.out.println("6 - Listar Acima do Valor");
        System.out.println("0 - Sair");

        System.out.print("Escolha: ");

        return sc.nextInt();
    }

    public String lerTexto(String msg){
        sc.nextLine();
        System.out.print(msg);
        return  sc.nextLine();
    }

    public double lerDouble(String msg){
        System.out.print(msg);
        return sc.nextDouble();
    }

    public int lerInt(String msg){
        System.out.print(msg);
        return sc.nextInt();
    }

    public void mostrarMensagem(String msg){
        System.out.print(msg);
    }
}
