package br.com.fiap.motohub.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MotoTest {

    @Test
    void deveCriarMotoDisponivelPorPadrao() {
        Moto moto = new Moto();
        assertTrue(moto.getDisponivel(), "Moto deveria ser criada como disponível por padrão");
    }

    @Test
    void deveAlterarDisponibilidadeDaMoto() {
        Moto moto = new Moto();
        moto.setDisponivel(false);
        assertFalse(moto.getDisponivel(), "Moto deveria ficar indisponível após alteração");
    }
}
