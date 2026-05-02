package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ContaTest {

    Conta conta;

    @BeforeEach
    void setUp() {
        conta = new Conta();
    }

    @Test
    void deveNotificarEstadoInicialComoAtiva() {
        conta.setEstado(conta.getEstado());
        assertEquals("Situacao da Conta: Ativa", conta.getEstado().getUltimaNotificacao());
    }

    @Test
    void deveNotificarDuasContas() {
        Conta conta1 = new Conta();
        Conta conta2 = new Conta();
        conta1.setEstado(ContaEstadoBloqueada.getInstance());
        conta2.setEstado(ContaEstadoEspecial.getInstance());
        assertEquals("Situacao da Conta: Bloqueada", conta1.getEstado().getUltimaNotificacao());
        assertEquals("Situacao da Conta: Especial", conta2.getEstado().getUltimaNotificacao());
    }

    @Test
    public void deveNotificarAoBloqueiarContaAtiva() {
        conta.setEstado(ContaEstadoAtiva.getInstance());
        assertTrue(conta.bloquear());
        assertEquals("Situacao da Conta: Bloqueada", conta.getEstado().getUltimaNotificacao());
    }

    @Test
    public void deveNotificarAoAtivarContaBloqueada() {
        conta.setEstado(ContaEstadoBloqueada.getInstance());
        assertTrue(conta.ativar());
        assertEquals("Situacao da Conta: Ativa", conta.getEstado().getUltimaNotificacao());
    }

    @Test
    public void deveNotificarAoTornarContaEspecial() {
        conta.setEstado(ContaEstadoAtiva.getInstance());
        assertTrue(conta.especial());
        assertEquals("Situacao da Conta: Especial", conta.getEstado().getUltimaNotificacao());
    }

    @Test
    public void deveNotificarAoEncerrarConta() {
        conta.setEstado(ContaEstadoAtiva.getInstance());
        assertTrue(conta.encerrar());
        assertEquals("Situacao da Conta: Encerrada", conta.getEstado().getUltimaNotificacao());
    }
}
