// Interface base que define o contrato para todos os estados
public interface EstadoUsina {
    void verificarTransicao(UsinaNuclear usina);
    String getNome();
}
