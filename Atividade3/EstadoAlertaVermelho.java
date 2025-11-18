public class EstadoAlertaVermelho implements EstadoUsina {
    
    public EstadoAlertaVermelho(UsinaNuclear contexto) {
        System.out.println("!!! ESTADO DE ALERTA VERMELHO ATIVADO !!!");
    }

    @Override
    public void ligar(UsinaNuclear contexto) { System.out.println("ERRO: Ação não permitida em Alerta Vermelho."); }

    @Override
    public void desligar(UsinaNuclear contexto) {
        System.out.println("Transição: Desligando de emergência. -> DESLIGADA");
        contexto.setEstado(new EstadoDesligada());
    }

    @Override
    public void verificarTemperatura(UsinaNuclear contexto, double temperatura) {
        System.out.println("Temperatura: " + temperatura + "°C. Estado Crítico mantido.");
        if (temperatura < 350.0) {
             System.out.println("Sucesso: Temperatura reduzida. Transição: Retornando ao ALERTA AMARELO.");
             contexto.setEstado(new EstadoAlertaAmarelo(contexto));
        }
    }

    @Override
    public void acionarSistemaResfriamento(UsinaNuclear contexto, boolean falha) {
        if (falha) {
            System.out.println("PERIGO! Falha do sistema de resfriamento. Transição: EMERGÊNCIA.");
            contexto.setEstado(new EstadoEmergencia());
        } else {
            System.out.println("Resfriamento em andamento. Tentando estabilizar.");
        }
    }
    
    @Override
    public void entrarEmManutencao(UsinaNuclear contexto) {
        System.out.println("ERRO: Ação de manutenção não é permitida em ALERTA VERMELHO.");
    }

    @Override
    public String toString() { return "ALERTA_VERMELHO"; }
}