package aula04;

public class Conta {
	
	    private int id;
	    private String tipo;
	    private double saldo;

	   
	    public Conta(int id, String tipo, double saldo) {
	        this.id = id;
	        this.tipo = tipo;
	        this.saldo = saldo;
	    }

	    // Getters
	    public int getId() {
	        return id;
	    }

	    public String getTipo() {
	        return tipo;
	    }

	    public double getSaldo() {
	        return saldo;
	    }

	    // Setters
	    public void setId(int id) {
	        this.id = id;
	    }

	    public void setTipo(String tipo) {
	        this.tipo = tipo;
	    }

	    public void setSaldo(double saldo) {
	        this.saldo = saldo;
	    }

	  
	    public void sacar(double valor) {
	        if (valor > 0 && valor <= saldo) {
	            saldo -= valor;
	            System.out.println("Saque de R$ " + valor + " realizado.");
	        } else {
	            System.out.println("Saque não realizado.");
	        }
	    }

	    public void depositar(double valor) {
	        if (valor > 0) {
	            saldo += valor;
	            System.out.println("Depósito de R$ " + valor + " realizado.");
	        } else {
	            System.out.println("Valor inválido.");
	        }
	    }

	    
	    public void mostrarInfo() {
	        System.out.println("Conta " + id + " - " + tipo + " - Saldo: R$ " + saldo);
	    }
	}

