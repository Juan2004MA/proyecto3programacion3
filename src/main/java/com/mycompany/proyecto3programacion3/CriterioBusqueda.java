package com.mycompany.proyecto3programacion3;

/**
 * Criterios opcionales para buscar vehículos.
 * Solo se comparan los campos que no sean {@code null} ni estén en blanco.
 */
public class CriterioBusqueda {

    private String placa;
    private String color;
    private String linea;
    private String modelo;
    private String propietario;

    public CriterioBusqueda() {
    }

    public CriterioBusqueda(String placa, String color, String linea, String modelo, String propietario) {
        this.placa = placa;
        this.color = color;
        this.linea = linea;
        this.modelo = modelo;
        this.propietario = propietario;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getLinea() {
        return linea;
    }

    public void setLinea(String linea) {
        this.linea = linea;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getPropietario() {
        return propietario;
    }

    public void setPropietario(String propietario) {
        this.propietario = propietario;
    }

    public boolean coincide(Vehiculo vehiculo) {
        if (vehiculo == null) {
            return false;
        }
        return coincideCampo(placa, vehiculo.getPlaca())
                && coincideCampo(color, vehiculo.getColor())
                && coincideCampo(linea, vehiculo.getLinea())
                && coincideCampo(modelo, vehiculo.getModelo())
                && coincideCampo(propietario, vehiculo.getPropietario());
    }

    private boolean coincideCampo(String criterio, String valor) {
        if (criterio == null || criterio.isBlank()) {
            return true;
        }
        if (valor == null) {
            return false;
        }
        return valor.equalsIgnoreCase(criterio.trim());
    }

    public boolean tieneAlgunCriterio() {
        return !esVacio(placa) || !esVacio(color) || !esVacio(linea)
                || !esVacio(modelo) || !esVacio(propietario);
    }

    private boolean esVacio(String texto) {
        return texto == null || texto.isBlank();
    }
}
