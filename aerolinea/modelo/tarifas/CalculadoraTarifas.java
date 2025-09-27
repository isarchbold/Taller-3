package uniandes.dpoo.aerolinea.modelo.tarifas;

import uniandes.dpoo.aerolinea.modelo.cliente.Cliente;
import uniandes.dpoo.aerolinea.modelo.Vuelo;
import uniandes.dpoo.aerolinea.modelo.Ruta;
import uniandes.dpoo.aerolinea.modelo.Aeropuerto;



public abstract class CalculadoraTarifas {
	
	public static final double IMPUESTO = 0.28;
	
	public int calcularTarifa(Vuelo vuelo, Cliente cliente) {
        int costoBase = calcularCostoBase(vuelo, cliente);
        double descuento = calcularPorcentajeDescuento(cliente);
        int costoConDescuento = (int) (costoBase * (1 - descuento));
        return calcularValorImpuestos(costoConDescuento);
    }
	
	public abstract int calcularCostoBase(Vuelo vuelo, Cliente cliente);
    public abstract double calcularPorcentajeDescuento(Cliente cliente);

    public int calcularDistanciaVuelo(Ruta ruta) {
        Aeropuerto origen = ruta.getOrigen();
        Aeropuerto destino = ruta.getDestino();
        return Aeropuerto.calcularDistancia(origen, destino);
    }

    public int calcularValorImpuestos(int costoBase) {
        return (int) (costoBase * (1 + IMPUESTO));
    }

}
