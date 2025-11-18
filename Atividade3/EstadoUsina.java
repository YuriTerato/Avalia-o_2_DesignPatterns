public interface EstadoUsina {
    void ligar(UsinaNuclear contexto);
    void desligar(UsinaNuclear contexto);
    void verificarTemperatura(UsinaNuclear contexto, double temperatura);
    void acionarSistemaResfriamento(UsinaNuclear contexto, boolean falha);
    void entrarEmManutencao(UsinaNuclear contexto);
}