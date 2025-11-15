// Estado de alerta amarelo
public class EstadoAlertaAmarelo implements EstadoUsina {

    private long inicioAlerta = System.currentTimeMillis();

    @Override
    public void verificarTransicao(UsinaNuclear usina) {
        long tempo = (System.currentTimeMillis() - inicioAlerta) / 1000;

        if (usina.getTemperatura() > 400 && tempo > 30) {
            usina.setEstado(new EstadoAlertaVermelho());
        } else if (usina.getTemperatura() <= 300) {
            usina.setEstado(new EstadoOperacaoNormal());
        }
    }

    @Override
    public String getNome() {
        return "ALERTA_AMARELO";
    }
}
