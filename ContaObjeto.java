package aula04;

public class ContaObjeto {
	public class TesteConta {
	    public static void main(String[] args) {
	        Conta conta = new Conta(123, "Corrente", 500.0);
	        
	        conta.mostrarInfo();
	        conta.depositar(100.0);
	        conta.sacar(50.0);
	        conta.mostrarInfo();
	    }
	}
}
