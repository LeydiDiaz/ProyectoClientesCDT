package model;

public class CDT {
    private int numeroCDT;
    private int cedula;

    public CDT() {
    }

    public CDT(int numeroCDT, int cedula) {
        this.numeroCDT = numeroCDT;
        this.cedula = cedula;
    }

    public int getNumeroCDT() {
        return numeroCDT;
    }

    public void setNumeroCDT(int numeroCDT) {
        this.numeroCDT = numeroCDT;
    }

    public int getCedula() {
        return cedula;
    }

    public void setCedula(int cedula) {
        this.cedula = cedula;
    }
}
