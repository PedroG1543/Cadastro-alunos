import java.io.Serializable;

public class Aluno implements Serializable {
    private static final long serialVersionUID = 1L;
    private int id;
    private String nome;
    private String cpf;
    private String email;
    private String telefone;
    private String dataNascimento;
    
    public Aluno(int id, String nome, String cpf, String email, String telefone, String dataNascimento) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
        this.telefone = telefone;
        this.dataNascimento = dataNascimento;
    }
    

    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getCpf() { return cpf; }
    public String getEmail() { return email; }
    public String getTelefone() { return telefone; }
    public String getDataNascimento() { return dataNascimento; }
    
  
    public void setId(int id) { this.id = id; }
    public void setNome(String nome) { this.nome = nome; }
    public void setCpf(String cpf) { this.cpf = cpf; }
    public void setEmail(String email) { this.email = email; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    public void setDataNascimento(String dataNascimento) { this.dataNascimento = dataNascimento; }
    
    @Override
    public String toString() {
        return String.format("ID: %d | Nome: %s | CPF: %s | Email: %s | Telefone: %s | Nascimento: %s", 
                id, nome, cpf, email, telefone, dataNascimento);
    }
}
