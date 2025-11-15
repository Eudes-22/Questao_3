// Estado de alerta vermelho
public class EstadoAlertaVermelho implements EstadoUsina {

    @Override
    public void verificarTransicao(UsinaNuclear usina) {
        if (!usina.isSistemaResfriamentoAtivo()) {
            usina.setEstado(new EstadoEmergencia());
        } else if (usina.getTemperatura() <= 350) {
            usina.setEstado(new EstadoAlertaAmarelo());
        }
    }

    @Override
    public String getNome() {
        return "ALERTA_VERMELHO";
    }
}

