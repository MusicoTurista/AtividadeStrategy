package main;

public class Produto {
    private float preco;
    private Desconto desconto;

    public Produto(float preco) {
        this.preco = preco;
    }

    public void setDesconto(Desconto desconto) {
        this.desconto = desconto;
    }

    public float calcularPrecoFinal() {
        return desconto.aplicar(preco);
    }
}
