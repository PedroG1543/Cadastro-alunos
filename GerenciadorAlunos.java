import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GerenciadorAlunos {
    private List<Aluno> alunos;
    private Random random;
    private static final String ARQUIVO_DADOS = "alunos.dat";
    
    public GerenciadorAlunos() {
        this.alunos = new ArrayList<>();
        this.random = new Random();
        carregarDados();
    }
    
    private int gerarIdAleatorio() {
        int id;
        do {
            id = 1000 + random.nextInt(9000);
        } while (buscarAlunoPorId(id) != null);
        return id;
    }
    
    public void adicionarAluno(Aluno aluno) {
        aluno.setId(gerarIdAleatorio());
        alunos.add(aluno);
        salvarDados();
    }
    
    public boolean removerAluno(int id) {
        boolean removido = alunos.removeIf(aluno -> aluno.getId() == id);
        if (removido) {
            salvarDados();
        }
        return removido;
    }
    
    public boolean atualizarAluno(Aluno alunoAtualizado) {
        for (int i = 0; i < alunos.size(); i++) {
            if (alunos.get(i).getId() == alunoAtualizado.getId()) {
                alunos.set(i, alunoAtualizado);
                salvarDados();
                return true;
            }
        }
        return false;
    }
    
    public Aluno buscarAlunoPorId(int id) {
        for (Aluno aluno : alunos) {
            if (aluno.getId() == id) {
                return aluno;
            }
        }
        return null;
    }
    
    public List<Aluno> buscarAlunoPorNome(String nome) {
        List<Aluno> resultado = new ArrayList<>();
        for (Aluno aluno : alunos) {
            if (aluno.getNome().toLowerCase().contains(nome.toLowerCase())) {
                resultado.add(aluno);
            }
        }
        return resultado;
    }
    
    public List<Aluno> listarTodosAlunos() {
        return new ArrayList<>(alunos);
    }
    
    public int getTotalAlunos() {
        return alunos.size();
    }
    
    private void salvarDados() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARQUIVO_DADOS))) {
            oos.writeObject(alunos);
        } catch (IOException e) {
            System.err.println("Erro ao salvar dados: " + e.getMessage());
        }
    }
    
    private void carregarDados() {
        File arquivo = new File(ARQUIVO_DADOS);
        if (arquivo.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARQUIVO_DADOS))) {
                alunos = (List<Aluno>) ois.readObject();
            } catch (IOException | ClassNotFoundException e) {
                System.err.println("Erro ao carregar dados: " + e.getMessage());
                alunos = new ArrayList<>();
            }
        }
    }
}
