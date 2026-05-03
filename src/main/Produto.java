package main;

public class Produto {
    private float preco;

    public Produto(float preco) {
        this.preco = preco;
    }

    public void aplicar10() {
        Desconto desconto = new Desconto10();
        this.preco = desconto.aplicar(this.preco);

    }

    public void aplicar20() {
        Desconto desconto = new Desconto20();
        this.preco = desconto.aplicar(this.preco);
    }

    public float getPreco() {
        return preco;
    }
}
