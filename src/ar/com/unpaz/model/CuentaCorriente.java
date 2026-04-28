package ar.com.unpaz.model;

public class CuentaCorriente  extends Cuenta{
	
	protected int idCuentaCorriente;
	
	public CuentaCorriente(String titular, int idcuenta, double saldo, String tipoMoneda) {
		super(titular, idcuenta, saldo, tipoMoneda);
		
	}

	
}
