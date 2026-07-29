package model;

public class ValorCDT {
    private int numeroCDT;
    private long valorCDT;

    public ValorCDT() {
    }

    public ValorCDT(int numeroCDT, long valorCDT) {
        this.numeroCDT = numeroCDT;
        this.valorCDT = valorCDT;
    }

    public int getNumeroCDT() {
        return numeroCDT;
    }

    public void setNumeroCDT(int numeroCDT) {
        this.numeroCDT = numeroCDT;
    }

    public long getValorCDT() {
        return valorCDT;
    }

    public void setValorCDT(long valorCDT) {
        this.valorCDT = valorCDT;
    }
}
