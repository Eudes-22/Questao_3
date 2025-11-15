// Classe principal que mantém o estado atual e gerencia as transições
public class UsinaNuclear {

    private EstadoUsina estadoAtual;
    private double temperatura;
    private boolean sistemaResfriamentoAtivo = true;
    private boolean modoManutencao = false;

    public UsinaNuclear() {
        this.estadoAtual = new EstadoDesligada(); // Estado inicial
    }

    public void setEstado(EstadoUsina novoEstado) {
        // Impede transições circulares ou perigosas
        if (!(estadoAtual instanceof EstadoEmergencia) &&
            (novoEstado instanceof EstadoDesligada)) {
            System.out.println("⚠️ Transição direta para DESLIGADA não é permitida!");
            return;
        }

        this.estadoAtual = novoEstado;
        System.out.println(">> Estado atual: " + novoEstado.getNome());
    }

    // Atualiza sensores e solicita verificação do estado
    public void atualizarLeituras(double temperatura, boolean sistemaResfriamentoAtivo) {
        this.temperatura = temperatura;
        this.sistemaResfriamentoAtivo = sistemaResfriamentoAtivo;
        estadoAtual.verificarTransicao(this);
    }

    public double getTemperatura() {
        return temperatura;
    }

    public boolean isSistemaResfriamentoAtivo() {
        return sistemaResfriamentoAtivo;
    }

    public void ativarModoManutencao() {
        modoManutencao = true;
        setEstado(new EstadoManutencao());
    }

    public void desativarModoManutencao() {
        modoManutencao = false;
        setEstado(new EstadoDesligada());
    }

    public boolean isModoManutencao() {
        return modoManutencao;
    }

    public EstadoUsina getEstadoAtual() {
        return estadoAtual;
    }
}
