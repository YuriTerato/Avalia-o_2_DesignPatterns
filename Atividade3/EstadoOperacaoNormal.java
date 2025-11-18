public class EstadoOperacaoNormal implements EstadoUsina {
    @Override
    public void ligar(UsinaNuclear contexto) {
        System.out.println("ERRO: A usina já está em OPERAÇÃO NORMAL.");
    }

    @Override
    public void desligar(UsinaNuclear contexto) {
        System.out.println("Transição: Desligando a usina. -> DESLIGADA");
        contexto.setEstado(new EstadoDesligada());
    }

    @Override
    public void verificarTemperatura(UsinaNuclear contexto, double temperatura) {
        if (temperatura > 300.0) {
            System.out.println("ALERTA: Temperatura crítica (" + temperatura + "°C). Transição: ALERTA AMARELO.");
            contexto.setEstado(new EstadoAlertaAmarelo(contexto));
        } else {
            System.out.println("Temperatura OK (" + temperatura + "°C). Continua em OPERAÇÃO NORMAL.");
        }
    }

    @Override
    public void acionarSistemaResfriamento(UsinaNuclear contexto, boolean falha) {
        if (!falha) {
            System.out.println("Sistema de resfriamento OK. Reduzindo temperatura.");
        } else {
             System.out.println("ERRO: Falha no sistema de resfriamento! Requer atenção.");
        }
    }
    
    @Override
    public void entrarEmManutencao(UsinaNuclear contexto) {
        System.out.println("Transição: Entrando em MANUTENÇÃO (sobreescreve estados normais).");
        contexto.setEstado(new EstadoManutencao(this)); // Passa o estado anterior para o modo Manutenção
    }
    
    @Override
    public String toString() { return "OPERAÇÃO_NORMAL"; }
}