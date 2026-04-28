package ar.com.unpaz.model;

public class CuentaCorriente  extends Cuenta{
	
	protected int idCuentaCorriente;
	protected double descubierto;
	
	public CuentaCorriente() {
		super(titular, idcuenta, saldo, tipoMoneda);
		
	}

	public void setDescubierto(String string) {
		
	}

	
}
