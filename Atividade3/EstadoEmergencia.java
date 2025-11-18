
public class EstadoEmergencia implements EstadoUsina {
    public EstadoEmergencia() {
        System.out.println("!!! CATASTROFE: ESTADO DE EMERGÊNCIA ATIVADO !!!");
    }

    @Override
    public void ligar(UsinaNuclear contexto) { System.out.println("Ação ignorada: Prioridade máxima é estabilizar."); }

    @Override
    public void desligar(UsinaNuclear contexto) {
        System.out.println("Desligamento de emergência iniciado.");
        contexto.setEstado(new EstadoDesligada());
    }

    @Override
    public void verificarTemperatura(UsinaNuclear contexto, double temperatura) {
        System.out.println("Ações automáticas de contenção em andamento.");
    }

    @Override
    public void acionarSistemaResfriamento(UsinaNuclear contexto, boolean falha) {
        if (falha) { System.out.println("Falha de resfriamento não pode ser resolvida neste estado."); }
    }
    
    @Override
    public void entrarEmManutencao(UsinaNuclear contexto) {
        System.out.println("ERRO: Manutenção não é possível em EMERGÊNCIA.");
    }

    @Override
    public String toString() { return "EMERGÊNCIA"; }
}