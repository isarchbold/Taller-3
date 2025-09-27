package uniandes.dpoo.aerolinea.modelo.tarifas;

import uniandes.dpoo.aerolinea.modelo.Vuelo;
import uniandes.dpoo.aerolinea.modelo.Ruta;
import uniandes.dpoo.aerolinea.modelo.cliente.Cliente;
import uniandes.dpoo.aerolinea.modelo.cliente.ClienteCorporativo;

public class CalculadoraTarifasTemporadaBaja extends CalculadoraTarifas {

    private static final int COSTO_POR_KM_NATURAL = 600;
    private static final int COSTO_POR_KM_CORPORATIVO = 900;

    private static final double DESCUENTO_PEQ = 0.2;
    private static final double DESCUENTO_MEDIANAS = 0.1;
    private static final double DESCUENTO_GRANDES = 0.2;

    @Override
    public int calcularCostoBase(Vuelo vuelo, Cliente cliente) {
        Ruta ruta = vuelo.getRuta();
        int distancia = calcularDistanciaVuelo(ruta);

        if (cliente.getTipoCliente().equals("Natural")) {
            return distancia * COSTO_POR_KM_NATURAL;
        } else {
            return distancia * COSTO_POR_KM_CORPORATIVO;
        }
    }

    @Override
    public double calcularPorcentajeDescuento(Cliente cliente) {
        if (cliente instanceof ClienteCorporativo) {
            int tamano = ((ClienteCorporativo) cliente).getTamanoEmpresa();

            if (tamano == ClienteCorporativo.PEQUENA) {
                return DESCUENTO_PEQ;
            } else if (tamano == ClienteCorporativo.MEDIANA) {
                return DESCUENTO_MEDIANAS;
            } else if (tamano == ClienteCorporativo.GRANDE) {
                return DESCUENTO_GRANDES;
            }
        }
        
        return 0.0;
    }
}


