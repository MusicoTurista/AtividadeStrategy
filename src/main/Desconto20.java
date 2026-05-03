package main;

public class Desconto20 implements Desconto{
    public float aplicar(float preco) {
        return preco * 0.8f;
    }
}
