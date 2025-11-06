package sistemaCompras.objetos;

public class Produtos implements Comparable<Produtos>{
    private String nome;
    private double preco;

    public Produtos(String nome, double preco){
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    @Override
    public int compareTo(Produtos outroProduto) {
        return Double.valueOf(this.preco).compareTo(Double.valueOf(outroProduto.getPreco()));
    }
}
