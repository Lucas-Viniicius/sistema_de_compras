package sistemaCompras;
import java.util.Collections;
import java.util.Scanner;

import sistemaCompras.objetos.CartaoCredito;
import sistemaCompras.objetos.Produtos;

import java.text.DecimalFormat;

public class MainLoja {

    static void pularLinha() {
        System.out.println(" ");
    }

    static void limparTela() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    public static void main(String[] agrs) {
        Scanner input = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("0.00");

        System.out.println("\n********************************************");
        System.out.println(" 🛍️ Olá, seja bem-vindo à área de compras! 🛍️");
        System.out.println("********************************************\n");
        System.out.print("Criamos um cartão para você. Informe o limite que deseja ter: ");
        double limite = input.nextDouble();
        input.nextLine();
        CartaoCredito cartao = new CartaoCredito(limite);
        pularLinha();
        System.out.println("🔛🔛 Muito bem, agora vamos às compras! 🔛🔛");
        pularLinha();

        int sair = 1;
        while (sair != 0) {

            System.out.print("\n💬 Informe o nome do produto que deseja comprar: ");
            String nome = input.nextLine();
            System.out.print("💵 Informe o preço: ");
            double preco = input.nextDouble();
            input.nextLine();
            Produtos produto = new Produtos(nome, preco);

            System.out.print("👀 Você confirma essa compra? (sim/não): ");
            String confirma = input.nextLine();

            if (confirma.equalsIgnoreCase("sim")) {
                int disponivel = cartao.comprar(produto);
                if (disponivel == 1) {
                    System.out.println("\n✅✅✅✅✅✅✅✅✅✅✅✅✅✅✅✅✅");
                    System.out.println("  Compra realizada com sucesso!");
                    System.out.println("✅✅✅✅✅✅✅✅✅✅✅✅✅✅✅✅✅\n");
                    System.out.print("Deseja comprar outro produto? (sim/não): ");
                    String novaCompra = input.nextLine();
                    if (novaCompra.equalsIgnoreCase("sim")) {
                        limparTela();
                        sair = disponivel;
                    } else {
                        limparTela();
                        Collections.sort(cartao.getCompras());
                        cartao.listarProdutos();
                        System.out.println("\nValor da fatura: R$" + df.format(cartao.getFatura()) + " reais");
                        System.out.println("Obrigado por escolher nossos produtos. Volte sempre! 🫶\n");
                        sair = 0;
                    }

                } else {
                    limparTela();
                    System.out.println("\n❌❌❌❌❌❌❌❌❌❌❌❌❌❌❌❌❌❌");
                    System.out.println("  Você não tem limite suficiente!");
                    System.out.println("❌❌❌❌❌❌❌❌❌❌❌❌❌❌❌❌❌❌\n");
                    Collections.sort(cartao.getCompras());
                    cartao.listarProdutos();
                    System.out.println("\nlimite atual é de: R$" + df.format(cartao.getLimite()) + " reais");
                    System.out.println("Valor da fatura: R$" + df.format(cartao.getFatura()) + " reais");
                    pularLinha();
                    sair = disponivel;
                }
            } else {
                limparTela();
                System.out.println("\nEncerrando...\n");
                sair = 0;
            }
        }
        input.close();
    }
}
