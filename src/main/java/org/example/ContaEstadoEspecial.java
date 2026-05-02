package org.example;

public class ContaEstadoEspecial extends ContaEstado {

    private ContaEstadoEspecial() {}

    private static ContaEstadoEspecial instance;

    public static ContaEstadoEspecial getInstance() {
        if (instance == null) {
            instance = new ContaEstadoEspecial();
        }
        return instance;
    }

    @Override
    public String getEstado() {
        return "Especial";
    }

    @Override
    public boolean ativar(Conta conta) {
        conta.setEstado(ContaEstadoAtiva.getInstance());
        return true;
    }

    @Override
    public boolean bloquear(Conta conta) {
        conta.setEstado(ContaEstadoBloqueada.getInstance());
        return true;
    }

    @Override
    public boolean encerrar(Conta conta) {
        conta.setEstado(ContaEstadoEncerrada.getInstance());
        return true;
    }
}
