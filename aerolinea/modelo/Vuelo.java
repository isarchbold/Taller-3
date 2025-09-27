package uniandes.dpoo.aerolinea.modelo;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import uniandes.dpoo.aerolinea.tiquetes.Tiquete;
import uniandes.dpoo.aerolinea.modelo.cliente.Cliente;
import uniandes.dpoo.aerolinea.modelo.tarifas.CalculadoraTarifas;

public class Vuelo {

    private Ruta ruta;
    private String fecha;
    private Avion avion;
    private Map<String, Tiquete> Tiquetes;

    public Vuelo(Ruta nRuta, String nFecha, Avion nAvion) {
        this.ruta = nRuta;
        this.fecha = nFecha;
        this.avion = nAvion;
        this.Tiquetes = new HashMap<>(); }

    public Ruta getRuta() {
        return ruta; }

    public String getFecha() {
        return fecha;}

    public Avion getAvion() {
        return avion;}

    public Collection<Tiquete> getTiquetes() {
        return Tiquetes.values(); }

    public int venderTiquetes(Cliente cliente, CalculadoraTarifas calculadora, List<String> codigos) {
        int vendidos = 0;

        for (String codigo : codigos) {
            if (Tiquetes.size() < avion.getCapacidad()) {
                int tarifa = calculadora.calcularTarifa(this, cliente);
                Tiquete t = new Tiquete(codigo, this, cliente, tarifa);
                Tiquetes.put(codigo, t);
                cliente.agregarTiquete(t);
                vendidos++;
            } else {
                break;
            }
        }

        return vendidos;
    }

    public Tiquete buscarTiquetePorCodigo(String codigo) {
        return Tiquetes.get(codigo); }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Vuelo)) return false;
        Vuelo vuelo = (Vuelo) o;
        return Objects.equals(ruta, vuelo.ruta) && Objects.equals(fecha, vuelo.fecha);}

    @Override
    public int hashCode() {
        return Objects.hash(ruta, fecha); }
}

