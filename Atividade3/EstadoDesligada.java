public class EstadoDesligada implements EstadoUsina {
    @Override
    public void ligar(UsinaNuclear contexto) {
        System.out.println("Transição: Iniciando operação. -> OPERAÇÃO NORMAL");
        contexto.setEstado(new EstadoOperacaoNormal());
    }

    @Override
    public void desligar(UsinaNuclear contexto) {
        System.out.println("A usina já está desligada.");
    }
    
    @Override
    public void verificarTemperatura(UsinaNuclear contexto, double temperatura) { /* Ação ignorada */ }
    @Override
    public void acionarSistemaResfriamento(UsinaNuclear contexto, boolean falha) { /* Ação ignorada */ }
    @Override
    public void entrarEmManutencao(UsinaNuclear contexto) { /* Ação ignorada */ }
    
    @Override
    public String toString() { return "DESLIGADA"; }
}