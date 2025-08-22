package aula04;

public class ObjetoUsuario {
	
	    public static void main(String[] args) {
	        Usuario user = new Usuario(1, "João Silva", 1234, "admin", "joao123");
	        
	        user.mostrarInfo();
	        
	        
	        user.setPermissao("user");
	        System.out.println("\nApós mudança de permissão:");
	        user.mostrarInfo();
	    }
	}

