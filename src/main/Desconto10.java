package main;

public class Desconto10 implements Desconto{
    public float aplicar(float preco) {
        return preco * 0.9f;
    }
}
