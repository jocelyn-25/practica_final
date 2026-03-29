package juego.core;

// Eventos puntuales que la simulacion emite hacia la maquina de estados.
public enum EventoJuego {
    NINGUNO,
    GOL_REAL_MADRID,
    GOL_BARCELONA,
    FALTA_A_FAVOR,
    FALTA_EN_CONTRA,
    PENAL_A_FAVOR,
    PENAL_EN_CONTRA,
    VICTORIA,
    DERROTA
}
