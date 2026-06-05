package dev.alamh.demo.jdk_demo;

import jakarta.validation.constraints.NotNull;

public class ArithmeticRequest {

    @NotNull
    private Double a;

    @NotNull
    private Double b;

    public ArithmeticRequest() {
    }

    public ArithmeticRequest(Double a, Double b) {
        this.a = a;
        this.b = b;
    }

    public Double getA() {
        return a;
    }

    public void setA(Double a) {
        this.a = a;
    }

    public Double getB() {
        return b;
    }

    public void setB(Double b) {
        this.b = b;
    }
}
