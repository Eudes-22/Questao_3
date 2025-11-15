// Estado de operação normal
public class EstadoOperacaoNormal implements EstadoUsina {

    @Override
    public void verificarTransicao(UsinaNuclear usina) {
        if (usina.getTemperatura() > 300) {
            usina.setEstado(new EstadoAlertaAmarelo());
        }
    }

    @Override
    public String getNome() {
        return "OPERACAO_NORMAL";
    }
}
