package org.example;

import java.util.Observable;
import java.util.Observer;

public abstract class ContaEstado implements Observer {

    private String ultimaNotificacao;

    public abstract String getEstado();

    public boolean bloquear(Conta conta) { return false; }
    public boolean ativar(Conta conta) { return false; }
    public boolean encerrar(Conta conta) { return false; }
    public boolean especial(Conta conta) { return false; }

    public String getUltimaNotificacao() {
        return this.ultimaNotificacao;
    }

    public void atualizarEstadoConta(Conta conta) {
        conta.addObserver(this);
    }

    public void update(Observable conta, Object arg1) {
        this.ultimaNotificacao = "Situacao da Conta: " + conta.toString();
    }
}
