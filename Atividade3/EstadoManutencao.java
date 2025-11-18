public class EstadoManutencao implements EstadoUsina {
    private EstadoUsina estadoAnterior;

    public EstadoManutencao(EstadoUsina estadoAnterior) {
        this.estadoAnterior = estadoAnterior;
        System.out.println("Modo Manutenção Ativado. Estado Anterior: " + estadoAnterior);
    }

    @Override
    public void ligar(UsinaNuclear contexto) {
        System.out.println("Ação ignorada: Usina em Manutenção.");
    }

    @Override
    public void desligar(UsinaNuclear contexto) {
        System.out.println("Saindo da Manutenção, retornando ao estado anterior: " + estadoAnterior);
        contexto.setEstado(estadoAnterior);
    }

    @Override
    public void verificarTemperatura(UsinaNuclear contexto, double temperatura) {
        System.out.println("Manutenção: Verificação manual de temperatura.");
    }
    @Override
    public void acionarSistemaResfriamento(UsinaNuclear contexto, boolean falha) {
        System.out.println("Manutenção: Teste de sistema de resfriamento.");
    }

    @Override
    public void entrarEmManutencao(UsinaNuclear contexto) {
        System.out.println("A usina já está em modo de Manutenção.");
    }

    @Override
    public String toString() { return "MANUTENÇÃO"; }
}