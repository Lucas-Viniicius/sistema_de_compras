package sistemaCompras.objetos;

import java.util.ArrayList;
import java.util.List;

public class CartaoCredito{
    private double limite;
    private List<Produtos> compras;
    private double fatura = 0;


    public CartaoCredito(double limite){
        this.limite = limite;
        this.compras = new ArrayList<>();
    }

    public int comprar(Produtos produto){
        if(this.limite >= produto.getPreco()){
            this.limite -= produto.getPreco();
            this.fatura += produto.getPreco();
            compras.add(produto);
            return 1;
        }
        return 0;
    }

    public void listarProdutos(){
        System.out.println("<><><><><><><><><><><>");
        System.out.println("  Lista de compras: ");
        System.out.println("<><><><><><><><><><><>");
        for(Produtos itens : compras){
            System.out.println("\nProduto: "+itens.getNome()+"\nPreço: "+itens.getPreco());
        }
        System.out.println("------------------------------------------");
    }

    public double getLimite() {
        return limite;
    }

    public List<Produtos> getCompras() {
        return compras;
    }

    public double getFatura() {
        return fatura;
    }    
}
