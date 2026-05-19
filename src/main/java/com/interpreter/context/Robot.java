package com.interpreter.context;

public class Robot {
    private int x = 0;
    private int y = 0;
    private String direccion = "NORTE"; // Por defecto

    public void avanzar(int pasos) {
        switch (direccion) {
            case "NORTE": y += pasos;
                break;
            case "SUR": y -= pasos;
                break;
            case "ESTE": x += pasos;
                break;
            case "OESTE": x -= pasos;
                break;
        }
        System.out.println("El robot avanzó " + pasos + " pasos hacia el " + direccion + ". Posición actual: (" + x + ", " + y + ")");
    }

    public void girar(String hacia) {
        if (hacia.equals("IZQUIERDA")) {
            switch (direccion) {
                case "NORTE":
                    direccion = "OESTE";
                    break;
                case "OESTE":
                    direccion = "SUR";
                    break;
                case "SUR":
                    direccion = "ESTE";
                    break;
                default:
                    direccion = "NORTE"; // ESTE
                    break;
            }
        } else if (hacia.equals("DERECHA")) {
            switch (direccion) {
                case "NORTE":
                    direccion = "ESTE";
                    break;
                case "ESTE":
                    direccion = "SUR";
                    break;
                case "SUR":
                    direccion = "OESTE";
                    break;
                default:
                    direccion = "NORTE"; // OESTE
                    break;
            }
        }
        System.out.println("El robot giró a la " + hacia + ". Ahora mira hacia el " + direccion);
    }

    // Getters para la posición y dirección 
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}