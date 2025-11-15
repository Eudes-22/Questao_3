// Estado de emergência — ponto crítico do sistema
public class EstadoEmergencia implements EstadoUsina {

    @Override
    public void verificarTransicao(UsinaNuclear usina) {
        System.out.println("🚨 Usina em estado de EMERGÊNCIA! Intervenção manual necessária!");
    }

    @Override
    public String getNome() {
        return "EMERGENCIA";
    }
}

