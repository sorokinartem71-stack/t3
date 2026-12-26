package ru.networkplan;

public class TextureVertex {
    private final double u, v;

    public TextureVertex(double u, double v) {
        this.u = u; this.v = v;
    }
    public double getU() { return u; }
    public double getV() { return v; }
}