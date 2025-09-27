package uniandes.dpoo.aerolinea.modelo.cliente;

import java.util.ArrayList;
import java.util.List;

import uniandes.dpoo.aerolinea.tiquetes.Tiquete;
import uniandes.dpoo.aerolinea.modelo.Vuelo;

public abstract class Cliente {

    private String identificador;
    private List<Tiquete> tiquetes;

    public Cliente(String nIdentificador) {
        this.identificador = nIdentificador;
        this.tiquetes = new ArrayList<>(); }

    public abstract String getTipoCliente();

    public String getIdentificador() {
        return identificador; }

    public void agregarTiquete(Tiquete tiquete) {
        tiquetes.add(tiquete); }

    public List<Tiquete> getTiquetes() {
        return tiquetes;}

    public int calcularValorTotalTiquetes() {
        int total = 0;
        for (Tiquete t : tiquetes) {
            total += t.getTarifa();
        }
        return total;
    }

    public void usarTiquetes(Vuelo vuelo) {
        for (Tiquete t : tiquetes) {
            if (t.getVuelo().equals(vuelo)) {
                t.marcarComoUsado();
            }
        }}
}
   
