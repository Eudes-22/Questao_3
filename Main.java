public class Main {
    public static void main(String[] args) throws InterruptedException {
        UsinaNuclear usina = new UsinaNuclear();

        usina.atualizarLeituras(120, true);  // DESLIGADA → OPERACAO_NORMAL
        usina.atualizarLeituras(310, true);  // OPERACAO_NORMAL → ALERTA_AMARELO

        Thread.sleep(31000); // Simula 31 segundos em alerta
        usina.atualizarLeituras(410, true);  // ALERTA_AMARELO → ALERTA_VERMELHO

        usina.atualizarLeituras(410, false); // ALERTA_VERMELHO → EMERGENCIA

        usina.ativarModoManutencao();        // Modo de manutenção (força override)
        usina.desativarModoManutencao();     // Retorna ao estado DESLIGADA
    }
}


