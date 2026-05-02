package org.example;

public class ContaEstadoAtiva extends ContaEstado {

    private ContaEstadoAtiva() {}

    private static ContaEstadoAtiva instance;

    public static ContaEstadoAtiva getInstance() {
        if (instance == null) {
            instance = new ContaEstadoAtiva();
        }
        return instance;
    }

    @Override
    public String getEstado() {
        return "Ativa";
    }

    @Override
    public boolean bloquear(Conta conta) {
        conta.setEstado(ContaEstadoBloqueada.getInstance());
        return true;
    }

    @Override
    public boolean especial(Conta conta) {
        conta.setEstado(ContaEstadoEspecial.getInstance());
        return true;
    }

    @Override
    public boolean encerrar(Conta conta) {
        conta.setEstado(ContaEstadoEncerrada.getInstance());
        return true;
    }
}
