// Estado de manutenção — sobrescreve os demais estados temporariamente
public class EstadoManutencao implements EstadoUsina {

    @Override
    public void verificarTransicao(UsinaNuclear usina) {
        System.out.println("🔧 Usina em modo de MANUTENÇÃO. Nenhuma transição será processada.");
    }

    @Override
    public String getNome() {
        return "MANUTENCAO";
    }
}

