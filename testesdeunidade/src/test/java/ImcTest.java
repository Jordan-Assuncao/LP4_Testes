import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ImcTest {


    @Test
    public void testMulherAbaixoDoPeso() {
        Imc pessoa = new Imc(50f, 1.70f, "F"); 
        assertEquals("Abaixo do peso", pessoa.calcularIMC());
    }

    @Test
    public void testMulherPesoNormal() {
        Imc pessoa = new Imc(65f, 1.70f, "F"); 
        assertEquals("Peso normal", pessoa.calcularIMC());
    }

    @Test
    public void testMulherMarginalmenteAcima() {
        Imc pessoa = new Imc(75f, 1.70f, "F"); 
        assertEquals("Marginalmente acima do peso", pessoa.calcularIMC());
    }

    @Test
    public void testMulherAcimaDoPesoIdeal() {
        Imc pessoa = new Imc(90f, 1.70f, "F"); 
        assertEquals("Acima do peso ideal", pessoa.calcularIMC());
    }

    @Test
    public void testMulherObesa() {
        Imc pessoa = new Imc(95f, 1.70f, "F"); 
        assertEquals("Obeso", pessoa.calcularIMC());
    }

    
    @Test
    public void testHomemAbaixoDoPeso() {
        Imc pessoa = new Imc(60f, 1.80f, "M"); 
        assertEquals("Abaixo do peso", pessoa.calcularIMC());
    }

    @Test
    public void testHomemPesoNormal() {
        Imc pessoa = new Imc(75f, 1.80f, "M"); 
        assertEquals("Peso normal", pessoa.calcularIMC());
    }

    @Test
    public void testHomemMarginalmenteAcima() {
        Imc pessoa = new Imc(86f, 1.80f, "M"); 
        assertEquals("Marginalmente acima do peso", pessoa.calcularIMC());
    }

    @Test
    public void testHomemAcimaDoPesoIdeal() {
        Imc pessoa = new Imc(95f, 1.80f, "M"); 
        assertEquals("Acima do peso ideal", pessoa.calcularIMC());
    }

    @Test
    public void testHomemObeso() {
        Imc pessoa = new Imc(100f, 1.75f, "M"); 
        assertEquals("Obeso", pessoa.calcularIMC());
    }


    @Test
    public void testSexoInvalido() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Imc pessoa = new Imc(70f, 1.75f, "X");
            pessoa.calcularIMC();
        });
        assertEquals("Sexo inválido", exception.getMessage());
    }
}
