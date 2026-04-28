package ar.com.unpaz.model;

public class Cuenta {
	
	protected String titular;
	protected int idcuenta;
	protected double saldo;
	protected String tipoMoneda;
	
	
	public Cuenta(String titular, int idcuenta, double saldo, String tipoMoneda) {
		super();
		this.titular = titular;
		this.idcuenta = idcuenta;
		this.saldo = saldo;
		this.tipoMoneda = tipoMoneda;
	}
	
	public String getTitular() {
		return titular;
	}
	public void setTitular(String titular) {
		this.titular = titular;
	}
	public int getIdcuenta() {
		return idcuenta;
	}
	public void setIdcuenta(int idcuenta) {
		this.idcuenta = idcuenta;
	}
	public double getSaldo() {
		return saldo;
	}
	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}
	public String getTipoMoneda() {
		return tipoMoneda;
	}
	public void setTipoMoneda(String tipoMoneda) {
		this.tipoMoneda = tipoMoneda;
	}
	
	
	
}
