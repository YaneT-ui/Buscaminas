package modelo;

import java.io.Serializable;

public class Casilla implements Serializable {

    private static final long serialVersionUID = 1L;

    private boolean tieneMina;
    private int minasAlrededor;
    private boolean descubierta;
    private boolean marcada;

    public Casilla() {
        this.tieneMina = false;
        this.minasAlrededor = 0;
        this.descubierta = false;
        this.marcada = false;
    }

    public boolean tieneMina() {
        return tieneMina;
    }

    public void setTieneMina(boolean tieneMina) {
        this.tieneMina = tieneMina;
    }

    public int getMinasAlrededor() {
        return minasAlrededor;
    }

    public void setMinasAlrededor(int minasAlrededor) {
        this.minasAlrededor = minasAlrededor;
    }

    public boolean estaDescubierta() {
        return descubierta;
    }

    public void setDescubierta(boolean descubierta) {
        this.descubierta = descubierta;
    }

    public boolean estaMarcada() {
        return marcada;
    }

    public void setMarcada(boolean marcada) {
        this.marcada = marcada;
    }

}