// Estado inicial da usina
public class EstadoDesligada implements EstadoUsina {

    @Override
    public void verificarTransicao(UsinaNuclear usina) {
        if (usina.getTemperatura() > 100 && !usina.isModoManutencao()) {
            usina.setEstado(new EstadoOperacaoNormal());
        }
    }

    @Override
    public String getNome() {
        return "DESLIGADA";
    }
}


