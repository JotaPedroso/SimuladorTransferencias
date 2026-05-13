package trasferencia;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import transferencia.Cliente;
import transferencia.Conta;

import static org.junit.jupiter.api.Assertions.*;

public class ContaTest {

    Cliente carlos;
    Cliente silvio;
    Conta contaCarlos;
    Conta contaSilvio;

    @BeforeEach
    void setUp() {
        carlos = new Cliente("Carlos", "12345678900", "1212324355");
        silvio = new Cliente("Silvio", "12124255890", "1212324312");

        contaCarlos = new Conta("00123", "123123", 2500, carlos);
        contaSilvio = new Conta("12345", "213132", 3500, silvio);
    }

    @Test
    public void RealizarTransacao(){
        contaCarlos.RealizarTransferencia(1000, contaSilvio);

        assertEquals(1500.00, contaCarlos.getSaldo());
        assertEquals(4500.00, contaSilvio.getSaldo());

    }

    @Test
    public void ValidarTransferenciaInvalida(){
        boolean resultado = contaCarlos.RealizarTransferencia(3500, contaSilvio);

        assertFalse(resultado);
    }

}
