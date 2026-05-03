package test;

import main.Produto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ProdutoTest {

    Produto produto;

    @BeforeEach
    public void setUp() {
        produto = new Produto(100);
    }

    @Test
    void naoDeveAplicarDesconto(){
       assertEquals(100, produto.getPreco());
    }

    @Test
    void DeveAplicarDesconto10(){
        produto.aplicar10();
        assertEquals(90, produto.getPreco());
    }

    @Test
    void DeveAplicarDesconto20(){
        produto.aplicar20();
        assertEquals(80, produto.getPreco());
    }
}
