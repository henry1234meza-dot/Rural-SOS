package com.example.ruralsos.refactor.sos;

public class ResultadoEnvioSOS {
    private final String canal;
    private final int enviados;
    private final boolean pendiente;

    public ResultadoEnvioSOS(String canal, int enviados, boolean pendiente) {
        this.canal = canal;
        this.enviados = enviados;
        this.pendiente = pendiente;
    }

    public String getCanal() { return canal; }
    public int getEnviados() { return enviados; }
    public boolean isPendiente() { return pendiente; }
    public boolean fueEnviado() { return enviados > 0; }
}
