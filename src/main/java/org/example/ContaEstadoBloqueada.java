package org.example;

public class ContaEstadoBloqueada extends ContaEstado {

    private ContaEstadoBloqueada() {}

    private static ContaEstadoBloqueada instance;

    public static ContaEstadoBloqueada getInstance() {
        if (instance == null) {
            instance = new ContaEstadoBloqueada();
        }
        return instance;
    }

    @Override
    public String getEstado() {
        return "Bloqueada";
    }

    @Override
    public boolean ativar(Conta conta) {
        conta.setEstado(ContaEstadoAtiva.getInstance());
        return true;
    }

    @Override
    public boolean encerrar(Conta conta) {
        conta.setEstado(ContaEstadoEncerrada.getInstance());
        return true;
    }
}
