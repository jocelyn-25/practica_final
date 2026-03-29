package juego.entidades;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

// Jugador vectorial con forma de perrito, orientacion, animacion y estado de turbo.
// Todo el dibujo queda DENTRO del rectangulo (x, y, ancho, alto) para no interferir con colisiones.
public class Jugador extends EntidadJuego {
    private String nombre;
    private int velocidad;
    private int velocidadBase;
    private int framesTurboRestantes;
    private Color colorCuerpo;
    private Color colorBorde;
    private Color colorDetalle;
    private double faseAnimacion;
    private int direccionX;
    private int direccionY;

    public Jugador(int x, int y, int ancho, int alto, int velocidad) {
        this("Jugador", x, y, ancho, alto, velocidad, Color.RED, Color.WHITE, Color.BLUE);
    }

    public Jugador(int x, int y, int ancho, int alto, int velocidad, Color colorCuerpo, Color colorBorde, Color colorDetalle) {
        this("Jugador", x, y, ancho, alto, velocidad, colorCuerpo, colorBorde, colorDetalle);
    }

    public Jugador(String nombre, int x, int y, int ancho, int alto, int velocidad, Color colorCuerpo, Color colorBorde, Color colorDetalle) {
        super(x, y, ancho, alto);
        this.nombre = nombre;
        this.velocidad = velocidad;
        this.velocidadBase = velocidad;
        this.framesTurboRestantes = 0;
        this.colorCuerpo = colorCuerpo;
        this.colorBorde = colorBorde;
        this.colorDetalle = colorDetalle;
        this.faseAnimacion = 0.0;
        this.direccionX = 1;
        this.direccionY = 0;
    }

    public void mover(int dx, int dy) {
        x += dx;
        y += dy;
    }

    @Override
    public void dibujar(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int oscilacion = (int) Math.round(Math.sin(faseAnimacion) * 1.0);
        int margen = 2;

        // zonas verticales: cabeza 40%, cuerpo 35%, patas 25%
        int cabezaTam   = (ancho - margen * 2) * 5 / 10;
        int cuerpoAncho = ancho - margen * 2;
        int cuerpoAlto  = alto * 3 / 10;
        int piernaAlto  = alto * 2 / 10;

        int cabezaY = y + margen + oscilacion;
        int cuerpoY = cabezaY + cabezaTam - 3;
        int pataY   = cuerpoY + cuerpoAlto;
        int cabezaX = x + (ancho - cabezaTam) / 2;
        int cuerpoX = x + margen;

        // sombra
        g2.setColor(new Color(0, 0, 0, 40));
        g2.fillOval(x + ancho / 4, y + alto - 3, ancho / 2, 4);

        // cuerpo / camiseta
        g2.setColor(colorCuerpo);
        g2.fillRoundRect(cuerpoX, cuerpoY, cuerpoAncho, cuerpoAlto, 8, 8);
        g2.setColor(colorBorde);
        g2.drawRoundRect(cuerpoX, cuerpoY, cuerpoAncho, cuerpoAlto, 8, 8);
        g2.setColor(colorDetalle);
        g2.fillRect(cuerpoX + cuerpoAncho / 2 - 2, cuerpoY + 2, 4, cuerpoAlto - 4);

        // patas
        int pataDeltX = (int) Math.round(Math.sin(faseAnimacion) * 2.0);
        g2.setStroke(new java.awt.BasicStroke(3, java.awt.BasicStroke.CAP_ROUND, java.awt.BasicStroke.JOIN_ROUND));
        g2.setColor(new Color(80, 50, 30));
        int p1x = cuerpoX + cuerpoAncho / 4;
        int p2x = cuerpoX + 3 * cuerpoAncho / 4;
        int pyFin = Math.min(pataY + piernaAlto, y + alto - margen);
        g2.drawLine(p1x, pataY, p1x + pataDeltX, pyFin);
        g2.drawLine(p2x, pataY, p2x - pataDeltX, pyFin);

        // cabeza
        g2.setStroke(new java.awt.BasicStroke(1));
        g2.setColor(new Color(210, 160, 90));
        g2.fillOval(cabezaX, cabezaY, cabezaTam, cabezaTam);
        g2.setColor(colorBorde);
        g2.drawOval(cabezaX, cabezaY, cabezaTam, cabezaTam);

        // orejas
        int orejaAncho = Math.max(5, cabezaTam / 4);
        int orejaAlto  = Math.max(7, cabezaTam * 2 / 5);
        g2.setColor(new Color(170, 110, 50));
        int oizqX = Math.max(x + margen, cabezaX - orejaAncho / 2);
        int oderX = Math.min(x + ancho - margen - orejaAncho, cabezaX + cabezaTam - orejaAncho / 2);
        g2.fillRoundRect(oizqX, cabezaY + 1, orejaAncho, orejaAlto, 4, 4);
        g2.fillRoundRect(oderX, cabezaY + 1, orejaAncho, orejaAlto, 4, 4);
        g2.setColor(colorBorde);
        g2.drawRoundRect(oizqX, cabezaY + 1, orejaAncho, orejaAlto, 4, 4);
        g2.drawRoundRect(oderX, cabezaY + 1, orejaAncho, orejaAlto, 4, 4);

        // ojo
        int ojoCX = cabezaX + cabezaTam / 2 + direccionX * Math.max(1, cabezaTam / 5);
        int ojoCY = cabezaY + cabezaTam / 3;
        ojoCX = Math.max(cabezaX + 2, Math.min(cabezaX + cabezaTam - 5, ojoCX));
        g2.setColor(new Color(30, 20, 10));
        g2.fillOval(ojoCX - 2, ojoCY - 2, 5, 5);
        g2.setColor(Color.WHITE);
        g2.fillOval(ojoCX - 1, ojoCY - 2, 2, 2);

        // hocico
        int hocicoTam = Math.max(5, cabezaTam / 3);
        int hocicoX   = cabezaX + cabezaTam / 2 - hocicoTam / 2 + direccionX * Math.max(1, cabezaTam / 6);
        int hocicoY   = cabezaY + cabezaTam / 2 + 1;
        hocicoX = Math.max(cabezaX + 1, Math.min(cabezaX + cabezaTam - hocicoTam - 1, hocicoX));
        g2.setColor(new Color(240, 200, 170));
        g2.fillRoundRect(hocicoX, hocicoY, hocicoTam, hocicoTam * 2 / 3, 3, 3);
        g2.setColor(new Color(60, 30, 20));
        g2.fillOval(hocicoX + hocicoTam / 2 - 2, hocicoY - 1, 5, 3);

        // lengua cuando tiene turbo
        if (framesTurboRestantes > 0) {
            g2.setColor(new Color(230, 80, 100));
            g2.fillRoundRect(hocicoX + hocicoTam / 2 - 2, hocicoY + hocicoTam / 2 - 1, 5, 6, 3, 3);
        }

        g2.dispose();
    }

    public void activarTurbo(int velocidadExtra, int duracionFrames) {
        velocidad = velocidadBase + velocidadExtra;
        framesTurboRestantes = duracionFrames;
    }

    public void actualizarEstado() {
        if (framesTurboRestantes > 0) {
            framesTurboRestantes--;
            if (framesTurboRestantes == 0) {
                velocidad = velocidadBase;
            }
        }
    }

    public boolean tieneTurboActivo() {
        return framesTurboRestantes > 0;
    }

    public int getFramesTurboRestantes() {
        return framesTurboRestantes;
    }

    public int getVelocidadBase() {
        return velocidadBase;
    }

    public int setVelocidadBase(int velocidadBase) {
        this.velocidadBase = velocidadBase;
        return velocidadBase;
    }

    public int getVelocidad() {
        return velocidad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setVelocidad(int velocidad) {
        this.velocidad = velocidad;
    }

    public void actualizarAnimacion(int dx, int dy) {
        int actividad = Math.abs(dx) + Math.abs(dy);
        if (actividad > 0) {
            faseAnimacion += 0.35;
            if (Math.abs(dx) >= Math.abs(dy)) {
                direccionX = dx > 0 ? 1 : -1;
                direccionY = dy == 0 ? 0 : (dy > 0 ? 1 : -1);
            } else {
                direccionY = dy > 0 ? 1 : -1;
                direccionX = dx == 0 ? 0 : (dx > 0 ? 1 : -1);
            }
        } else {
            faseAnimacion += 0.08;
        }
    }
}
