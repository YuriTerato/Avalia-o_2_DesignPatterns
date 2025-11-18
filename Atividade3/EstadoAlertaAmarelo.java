public class EstadoAlertaAmarelo implements EstadoUsina {
    private long inicioAlerta = System.currentTimeMillis();
    

    public EstadoAlertaAmarelo(UsinaNuclear contexto) {
        this.inicioAlerta = contexto.getTempoSistema(); // Usa tempo do contexto para simular
        System.out.println("Alerta Amarelo ativado às " + this.inicioAlerta + "s.");
    }

    @Override
    public void ligar(UsinaNuclear contexto) { System.out.println("ERRO: Ação não permitida em Alerta Amarelo."); }

    @Override
    public void desligar(UsinaNuclear contexto) {
        System.out.println("Transição: Desligando sob alerta. -> DESLIGADA");
        contexto.setEstado(new EstadoDesligada());
    }

    @Override
    public void verificarTemperatura(UsinaNuclear contexto, double temperatura) {
        long tempoAtual = contexto.getTempoSistema();
        long duracaoAlerta = (tempoAtual - inicioAlerta); // Em segundos (simulação)
        
        System.out.println("Temperatura: " + temperatura + "°C. Duração do Alerta: " + duracaoAlerta + "s.");
        
        if (temperatura > 400.0 && duracaoAlerta > 30) {
            System.out.println("CRÍTICO: Temp. alta por > 30s. Transição: ALERTA VERMELHO.");
            contexto.setEstado(new EstadoAlertaVermelho(contexto));
        } else if (temperatura <= 300.0) {
            System.out.println("Temperatura estabilizada. Transição: Retornando para OPERAÇÃO NORMAL.");
            contexto.setEstado(new EstadoOperacaoNormal());
        } else {
            System.out.println("Atenção: Alerta Amarelo mantido.");
        }
    }

    @Override
    public void acionarSistemaResfriamento(UsinaNuclear contexto, boolean falha) {
        if (falha) {
            System.out.println("CRÍTICO: Falha no resfriamento em Alerta Amarelo. Verificar imediatamente!");
        } else {
            System.out.println("Resfriamento em progresso.");
        }
    }

    @Override
    public void entrarEmManutencao(UsinaNuclear contexto) {
        System.out.println("Transição: Entrando em MANUTENÇÃO (sobreescreve estados normais).");
        contexto.setEstado(new EstadoManutencao(this));
    }

    @Override
    public String toString() { return "ALERTA_AMARELO"; }
}