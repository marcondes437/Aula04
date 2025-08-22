package aula04;

public class Fornecedor {

	    private int id;
	    private String razaoSocial;
	    private String nomeFantasia;
	    private String cnpj;
	    private String endereco;
	    private String fone;
	    private String email;
	    private String inscricaoEstadual;
	    
	
	    public Fornecedor(int id, String razaoSocial, String nomeFantasia, String cnpj, 
	                     String endereco, String fone, String email, String inscricaoEstadual) {
	        this.id = id;
	        this.razaoSocial = razaoSocial;
	        this.nomeFantasia = nomeFantasia;
	        this.cnpj = cnpj;
	        this.endereco = endereco;
	        this.fone = fone;
	        this.email = email;
	        this.inscricaoEstadual = inscricaoEstadual;
	    }
	    
	    // Getters
	    public int getId() { 
	        return id; 
	    }
	    
	    public String getRazaoSocial() { 
	        return razaoSocial; 
	    }
	    
	    public String getNomeFantasia() { 
	        return nomeFantasia; 
	    }
	    
	    public String getCnpj() { 
	        return cnpj; 
	    }
	    
	    public String getEndereco() { 
	        return endereco; 
	    }
	    
	    public String getFone() { 
	        return fone; 
	    }
	    
	    public String getEmail() { 
	        return email; 
	    }
	    
	    public String getInscricaoEstadual() { 
	        return inscricaoEstadual; 
	    }
	    
	    // Setters
	    public void setId(int id) { 
	        this.id = id; 
	    }
	    
	    public void setRazaoSocial(String razaoSocial) { 
	        this.razaoSocial = razaoSocial; 
	    }
	    
	    public void setNomeFantasia(String nomeFantasia) { 
	        this.nomeFantasia = nomeFantasia; 
	    }
	    
	    public void setCnpj(String cnpj) { 
	        this.cnpj = cnpj; 
	    }
	    
	    public void setEndereco(String endereco) { 
	        this.endereco = endereco; 
	    }
	    
	    public void setFone(String fone) { 
	        this.fone = fone; 
	    }
	    
	    public void setEmail(String email) { 
	        this.email = email; 
	    }
	    
	    public void setInscricaoEstadual(String inscricaoEstadual) { 
	        this.inscricaoEstadual = inscricaoEstadual; 
	    }
	    
	   
	    public void cadastrarFornecedor() {
	        System.out.println("Fornecedor cadastrado:");
	        System.out.println("ID: " + id + " | " + nomeFantasia);
	        System.out.println("CNPJ: " + cnpj);
	    }
	    
	    public void mostrarInfo() {
	        System.out.println("=== INFORMAÇÕES DO FORNECEDOR ===");
	        System.out.println("ID: " + id);
	        System.out.println("Razão Social: " + razaoSocial);
	        System.out.println("Nome Fantasia: " + nomeFantasia);
	        System.out.println("CNPJ: " + cnpj);
	        System.out.println("Endereço: " + endereco);
	        System.out.println("Telefone: " + fone);
	        System.out.println("Email: " + email);
	        System.out.println("Inscrição Estadual: " + inscricaoEstadual);
	    }
	    
	    public void atualizarDados() {
	        System.out.println("Dados do fornecedor " + nomeFantasia + " atualizados!");
	    }
	    
	    public void enviarEmail() {
	        System.out.println("Enviando email para: " + email);
	    }
	}


