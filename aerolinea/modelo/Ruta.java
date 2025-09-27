package uniandes.dpoo.aerolinea.modelo;

/**
 * Esta clase tiene la información de una ruta entre dos aeropuertos que cubre una aerolínea.
 */

public class Ruta 
{
   
	private Aeropuerto origen;
	private Aeropuerto destino;
	private String horaSalida;
	private String horaLlegada;
	private String codigoRuta;
	
	
	public Ruta(Aeropuerto nOrigen, Aeropuerto nDestino, String nHoraSalida, String nHoraLlegada, String nCodigoRuta ) {
		
		this.origen = nOrigen;
		this.destino = nDestino;
		this.horaSalida = nHoraSalida;
		this.horaLlegada = nHoraLlegada;
		this.codigoRuta = nCodigoRuta;
	}
	

    public String getCodigoRuta() {return codigoRuta; }

    public Aeropuerto getOrigen() {return origen; }

    public Aeropuerto getDestino() {return destino; }

    public String getHoraSalida() {return horaSalida; }

    public String getHoraLlegada() { return horaLlegada; }
    
    
    /**
     * Dada la hora de Salida y la hora de Llegada, retorna la duracion del vuelo.
     * 
     * Llama a getMinutos y getHoras y saca el tiempo en minutos
     * @param horaSalida y horaLlegada en formato 715 o 2316
     * @return El tiempo en minutos que dura el vuelo
     */
    
    public int getDuracion() {
        
    	int horasSalida = getHoras(horaSalida);
        int minutosSalida = getMinutos(horaSalida);
        int horasLlegada = getHoras(horaLlegada);
        int minutosLlegada = getMinutos(horaLlegada);

        int totalSalida = horasSalida * 60 + minutosSalida;
        int totalLlegada = horasLlegada * 60 + minutosLlegada;

        int duracion = totalLlegada - totalSalida;

        if (duracion < 0) {
            duracion += 24 * 60; //Esto en caso de que el vuelo llegue al día siguiente
        }

        return duracion;
    }
    

    /**
     * Dada una cadena con una hora y minutos, retorna los minutos.
     * 
     * Por ejemplo, para la cadena '715' retorna 15.
     * @param horaCompleta Una cadena con una hora, donde los minutos siempre ocupan los dos últimos caracteres
     * @return Una cantidad de minutos entre 0 y 59
     */
    
    public static int getMinutos( String horaCompleta )
    {
        int minutos = Integer.parseInt( horaCompleta ) % 100;
        return minutos;
    }

    /**
     * Dada una cadena con una hora y minutos, retorna las horas.
     * 
     * Por ejemplo, para la cadena '715' retorna 7.
     * @param horaCompleta Una cadena con una hora, donde los minutos siempre ocupan los dos últimos caracteres
     * @return Una cantidad de horas entre 0 y 23
     */
    
    public static int getHoras( String horaCompleta )
    {
        int horas = Integer.parseInt( horaCompleta ) / 100;
        return horas;
    }
    

    

    
}
