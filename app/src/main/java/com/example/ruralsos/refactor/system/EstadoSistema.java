package com.example.ruralsos.refactor.system;

public class EstadoSistema {
    private final String texto;
    private final int color;

    public EstadoSistema(String texto, int color) {
        this.texto = texto;
        this.color = color;
    }

    public String getTexto() { return texto; }
    public int getColor() { return color; }
}
