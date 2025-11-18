public class UsinaNuclear {
    private EstadoUsina estado;
    private long tempoSistema = 0; 

    public UsinaNuclear() {
        this.estado = new EstadoDesligada();
        System.out.println("Sistema de Controle de Usina Inicializado.");
    }

    public void setEstado(EstadoUsina novoEstado) {
        this.estado = novoEstado;
        System.out.println("-> Estado Atual: " + novoEstado);
    }
    
    public EstadoUsina getEstado() {
        return this.estado;
    }
    
    public long getTempoSistema() {
        this.tempoSistema += 15; 
        return this.tempoSistema;
    }

    public void ligar() { estado.ligar(this); }
    public void desligar() { estado.desligar(this); }
    public void verificarTemperatura(double temperatura) { estado.verificarTemperatura(this, temperatura); }
    public void acionarSistemaResfriamento(boolean falha) { estado.acionarSistemaResfriamento(this, falha); }
    public void entrarEmManutencao() { estado.entrarEmManutencao(this); }
}