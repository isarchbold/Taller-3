package uniandes.dpoo.aerolinea.modelo.cliente;

public class ClienteNatural extends Cliente {
	
	public static final String NATURAL = "Natural";
	public String nombrePersona;
	
	public ClienteNatural(String nIdentificador, String nNombre) {
		
		super(nIdentificador);
		this.nombrePersona = nNombre;
		
	}
	
	@Override
    public String getTipoCliente() { return NATURAL;}
	
	
	@Override
    public String getIdentificador() {return super.getIdentificador(); }
	
	public String getNombre() {return this.nombrePersona; }
}