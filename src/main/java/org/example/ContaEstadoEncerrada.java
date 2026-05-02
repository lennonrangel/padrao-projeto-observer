package org.example;

public class ContaEstadoEncerrada extends ContaEstado {

    private ContaEstadoEncerrada() {}

    private static ContaEstadoEncerrada instance;

    public static ContaEstadoEncerrada getInstance() {
        if (instance == null) {
            instance = new ContaEstadoEncerrada();
        }
        return instance;
    }

    @Override
    public String getEstado() {
        return "Encerrada";
    }
}
