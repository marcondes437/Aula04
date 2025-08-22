package aula04;

public class FornecedorObjeto {

	    public static void main(String[] args) {
	        Fornecedor fornecedor1 = new Fornecedor(
	            1001, 
	            "Tech Solutions Ltda", 
	            "TechSol", 
	            "12.345.678/0001-90", 
	            "Av. Paulista, 1000 - São Paulo/SP", 
	            "(11) 3333-4444", 
	            "contato@techsol.com", 
	            "123.456.789.012"
	        );
	        
	        Fornecedor fornecedor2 = new Fornecedor(
	            1002, 
	            "Materiais Construção S/A", 
	            "MatCon", 
	            "98.765.432/0001-10", 
	            "Rua das Flores, 500 - Rio de Janeiro/RJ", 
	            "(21) 2222-3333", 
	            "vendas@matcon.com", 
	            "987.654.321.098"
	        );
	        
	        fornecedor1.cadastrarFornecedor();
	        fornecedor1.mostrarInfo();
	        fornecedor1.enviarEmail();
	        
	        System.out.println();
	        
	        fornecedor2.cadastrarFornecedor();
	        fornecedor2.mostrarInfo();
	        fornecedor2.atualizarDados();
	    }
	}

