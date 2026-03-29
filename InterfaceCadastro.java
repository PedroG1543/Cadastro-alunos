import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.text.MaskFormatter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public class InterfaceCadastro extends JFrame {
    private GerenciadorAlunos gerenciador;
    private JTextField txtNome, txtCpf, txtEmail, txtTelefone;
    private JFormattedTextField txtDataNascimento;
    private JTable tabelaAlunos;
    private DefaultTableModel modeloTabela;
    private JButton btnAdicionar, btnAtualizar, btnRemover;
    
    public InterfaceCadastro() {
        gerenciador = new GerenciadorAlunos();
        inicializarComponentes();
        configurarJanela();
        adicionarEventos();
    }
    
    private void inicializarComponentes() {
  
        Color fundoEscuro = new Color(30, 30, 30);
        Color textoClaro = new Color(220, 220, 220);
        
  
        JPanel painelFormulario = new JPanel();
        painelFormulario.setBackground(fundoEscuro);
        painelFormulario.setLayout(new BoxLayout(painelFormulario, BoxLayout.Y_AXIS));
        
    
        JPanel painelNome = new JPanel(new FlowLayout(FlowLayout.LEFT));
        painelNome.setBackground(fundoEscuro);
        JLabel lblNome = new JLabel("Nome: ");
        lblNome.setForeground(textoClaro);
        txtNome = new JTextField(20); // Reduzido para 20
        txtNome.setBackground(Color.WHITE);
        txtNome.setForeground(Color.BLACK);
        txtNome.setCaretColor(Color.BLACK);
        txtNome.setFont(new Font("Arial", Font.PLAIN, 12)); // Reduzido para 12
        txtNome.setPreferredSize(new Dimension(280, 25)); // Reduzido
        painelNome.add(lblNome);
        painelNome.add(txtNome);
        
    
        JPanel painelCpf = new JPanel(new FlowLayout(FlowLayout.LEFT));
        painelCpf.setBackground(fundoEscuro);
        JLabel lblCpf = new JLabel("CPF: ");
        lblCpf.setForeground(textoClaro);
        txtCpf = new JTextField(15); // Reduzido para 15
        txtCpf.setBackground(Color.WHITE);
        txtCpf.setForeground(Color.BLACK);
        txtCpf.setCaretColor(Color.BLACK);
        txtCpf.setFont(new Font("Arial", Font.PLAIN, 12)); // Reduzido para 12
        txtCpf.setPreferredSize(new Dimension(180, 25)); // Reduzido
        txtCpf.setDocument(new LimitarDigitos(11));
        painelCpf.add(lblCpf);
        painelCpf.add(txtCpf);
        
   
        JPanel painelEmail = new JPanel(new FlowLayout(FlowLayout.LEFT));
        painelEmail.setBackground(fundoEscuro);
        JLabel lblEmail = new JLabel("Email: ");
        lblEmail.setForeground(textoClaro);
        txtEmail = new JTextField(20); // Reduzido para 20
        txtEmail.setBackground(Color.WHITE);
        txtEmail.setForeground(Color.BLACK);
        txtEmail.setCaretColor(Color.BLACK);
        txtEmail.setFont(new Font("Arial", Font.PLAIN, 12)); // Reduzido para 12
        txtEmail.setPreferredSize(new Dimension(280, 25)); // Reduzido
        painelEmail.add(lblEmail);
        painelEmail.add(txtEmail);
        
  
        JPanel painelTelefone = new JPanel(new FlowLayout(FlowLayout.LEFT));
        painelTelefone.setBackground(fundoEscuro);
        JLabel lblTelefone = new JLabel("Telefone: ");
        lblTelefone.setForeground(textoClaro);
        txtTelefone = new JTextField(15); // Reduzido para 15
        txtTelefone.setBackground(Color.WHITE);
        txtTelefone.setForeground(Color.BLACK);
        txtTelefone.setCaretColor(Color.BLACK);
        txtTelefone.setFont(new Font("Arial", Font.PLAIN, 12)); // Reduzido para 12
        txtTelefone.setPreferredSize(new Dimension(180, 25)); // Reduzido
        txtTelefone.setDocument(new LimitarDigitos(11));
        painelTelefone.add(lblTelefone);
        painelTelefone.add(txtTelefone);
        
      
        JPanel painelData = new JPanel(new FlowLayout(FlowLayout.LEFT));
        painelData.setBackground(fundoEscuro);
        JLabel lblDataNascimento = new JLabel("Data Nascimento: ");
        lblDataNascimento.setForeground(textoClaro);
        
        try {
            MaskFormatter mascaraData = new MaskFormatter("##/##/####");
            txtDataNascimento = new JFormattedTextField(mascaraData);
            txtDataNascimento.setBackground(Color.WHITE);
            txtDataNascimento.setForeground(Color.BLACK);
            txtDataNascimento.setCaretColor(Color.BLACK);
            txtDataNascimento.setFont(new Font("Arial", Font.PLAIN, 12));
            txtDataNascimento.setPreferredSize(new Dimension(150, 25));
        } catch (ParseException e) {
            txtDataNascimento = new JFormattedTextField();
            txtDataNascimento.setBackground(Color.WHITE);
            txtDataNascimento.setForeground(Color.BLACK);
            txtDataNascimento.setCaretColor(Color.BLACK);
            txtDataNascimento.setFont(new Font("Arial", Font.PLAIN, 12));
            txtDataNascimento.setPreferredSize(new Dimension(150, 25));
        }
        
        painelData.add(lblDataNascimento);
        painelData.add(txtDataNascimento);
        
   
        painelFormulario.add(painelNome);
        painelFormulario.add(painelCpf);
        painelFormulario.add(painelEmail);
        painelFormulario.add(painelTelefone);
        painelFormulario.add(painelData);
        

        JPanel painelBotoes = new JPanel(new GridLayout(3, 1, 5, 5));
        painelBotoes.setBackground(fundoEscuro);
        painelBotoes.setMaximumSize(new Dimension(150, 90));
        

        btnAdicionar = new JButton("CADASTRAR");
        btnAtualizar = new JButton("ATUALIZAR");
        btnRemover = new JButton("REMOVER");
        

        btnAdicionar.setContentAreaFilled(false);
        btnAdicionar.setOpaque(true);
        btnAdicionar.setBackground(new Color(0, 150, 0));
        btnAdicionar.setForeground(Color.WHITE);
        
        btnAtualizar.setContentAreaFilled(false);
        btnAtualizar.setOpaque(true);
        btnAtualizar.setBackground(new Color(0, 120, 215));
        btnAtualizar.setForeground(Color.WHITE);
        
        btnRemover.setContentAreaFilled(false);
        btnRemover.setOpaque(true);
        btnRemover.setBackground(new Color(200, 50, 50));
        btnRemover.setForeground(Color.WHITE);
        
        painelBotoes.add(btnAdicionar);
        painelBotoes.add(btnAtualizar);
        painelBotoes.add(btnRemover);
        
   
        modeloTabela = new DefaultTableModel();
        modeloTabela.addColumn("ID");
        modeloTabela.addColumn("Nome");
        modeloTabela.addColumn("CPF");
        modeloTabela.addColumn("Email");
        modeloTabela.addColumn("Telefone");
        modeloTabela.addColumn("Data Nasc.");
        
        tabelaAlunos = new JTable(modeloTabela);
        JScrollPane scrollPane = new JScrollPane(tabelaAlunos);
        tabelaAlunos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
   
        tabelaAlunos.setBackground(new Color(40, 40, 40));
        tabelaAlunos.setForeground(textoClaro);
        tabelaAlunos.getTableHeader().setBackground(new Color(60, 60, 60));
        tabelaAlunos.getTableHeader().setForeground(textoClaro);
        tabelaAlunos.setGridColor(new Color(80, 80, 80));
        tabelaAlunos.setFont(new Font("Arial", Font.PLAIN, 12));
        scrollPane.getViewport().setBackground(new Color(40, 40, 40));
        
  
        setLayout(new BorderLayout());
        
     
        JPanel painelBotoesContainer = new JPanel(new FlowLayout(FlowLayout.LEFT));
        painelBotoesContainer.setBackground(fundoEscuro);
        painelBotoesContainer.add(painelBotoes);
        
  
        JPanel painelSuperior = new JPanel(new BorderLayout());
        painelSuperior.setBackground(fundoEscuro);
        painelSuperior.setPreferredSize(new Dimension(800, 300));
        
 
        JPanel painelCentral = new JPanel(new BorderLayout());
        painelCentral.setBackground(fundoEscuro);
        painelCentral.add(painelFormulario, BorderLayout.CENTER);
        painelCentral.add(painelBotoesContainer, BorderLayout.WEST);
        
        painelSuperior.add(painelCentral, BorderLayout.CENTER);
        

        JPanel painelInferior = new JPanel(new BorderLayout());
        painelInferior.setBackground(fundoEscuro);
        painelInferior.add(scrollPane, BorderLayout.CENTER);
        
        add(painelSuperior, BorderLayout.CENTER);
        add(painelInferior, BorderLayout.SOUTH);
    }
    
    private void configurarJanela() {
        setTitle("Sistema de Cadastro de Alunos");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(true);
        
  
        getContentPane().setBackground(Color.BLACK);
    }
    
    private void adicionarEventos() {
        btnAdicionar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                adicionarAluno();
            }
        });
        
        btnAtualizar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                atualizarAluno();
            }
        });
        
        btnRemover.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                removerAluno();
            }
        });
        
        tabelaAlunos.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                carregarDadosSelecionados();
            }
        });
    }
    
    private void adicionarAluno() {
        try {
  
            int linhaSelecionada = tabelaAlunos.getSelectedRow();
            if (linhaSelecionada != -1) {
                JOptionPane.showMessageDialog(this, "Não é possível cadastrar enquanto há um aluno selecionado. Deseja limpar a seleção?", 
                    "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            String nome = txtNome.getText().trim();
            String cpf = txtCpf.getText().trim();
            String email = txtEmail.getText().trim();
            String telefone = txtTelefone.getText().trim();
            String dataNascimento = txtDataNascimento.getText().trim();
            // Remover underscores e barras da máscara
            if (dataNascimento.contains("_")) {
                dataNascimento = dataNascimento.replace("_", "");
            }
            if (dataNascimento.contains("/")) {
                dataNascimento = dataNascimento.replace("/", "");
            }
            
            // Validação da data
            if (dataNascimento.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Data de nascimento é obrigatória!", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (dataNascimento.length() != 8) {
                JOptionPane.showMessageDialog(this, "Data de nascimento deve ter 8 dígitos (DDMMAAAA)!", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
        
            if (nome.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nome é obrigatório!", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (cpf.isEmpty()) {
                JOptionPane.showMessageDialog(this, "CPF é obrigatório!", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (cpf.length() != 11) {
                JOptionPane.showMessageDialog(this, "CPF deve ter exatamente 11 dígitos!", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (!cpf.matches("\\d+")) {
                JOptionPane.showMessageDialog(this, "CPF deve conter apenas números!", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (!telefone.isEmpty() && telefone.length() != 11) {
                JOptionPane.showMessageDialog(this, "Telefone deve ter exatamente 11 dígitos (com DDD)!", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (!telefone.isEmpty() && !telefone.matches("\\d+")) {
                JOptionPane.showMessageDialog(this, "Telefone deve conter apenas números!", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (!email.isEmpty() && !email.contains("@")) {
                JOptionPane.showMessageDialog(this, "Email deve ser válido!", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Formatar data para exibição
            String dataFormatada = "";
            if (dataNascimento.length() == 8) {
                dataFormatada = dataNascimento.substring(0, 2) + "/" + 
                               dataNascimento.substring(2, 4) + "/" + 
                               dataNascimento.substring(4, 8);
            }
            
            Aluno aluno = new Aluno(0, nome, cpf, email, telefone, dataFormatada);
            gerenciador.adicionarAluno(aluno);
            
            atualizarTabela();
            limparCampos();
            JOptionPane.showMessageDialog(this, "Aluno cadastrado com sucesso! ID gerado: " + aluno.getId(), "Sucesso", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao cadastrar aluno: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void atualizarAluno() {
        try {
            int linhaSelecionada = tabelaAlunos.getSelectedRow();
            if (linhaSelecionada == -1) {
                JOptionPane.showMessageDialog(this, "Selecione um aluno para atualizar!", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            int id = (int) modeloTabela.getValueAt(linhaSelecionada, 0);
            Aluno aluno = gerenciador.buscarAlunoPorId(id);
            
            if (aluno != null) {
                aluno.setNome(txtNome.getText().trim());
                aluno.setCpf(txtCpf.getText().trim());
                aluno.setEmail(txtEmail.getText().trim());
                aluno.setTelefone(txtTelefone.getText().trim());
                
                // Formatar data para atualização
                String dataNascimento = txtDataNascimento.getText().trim();
                // Remover underscores e barras da máscara
                if (dataNascimento.contains("_")) {
                    dataNascimento = dataNascimento.replace("_", "");
                }
                if (dataNascimento.contains("/")) {
                    dataNascimento = dataNascimento.replace("/", "");
                }
                
                String dataFormatada = "";
                if (dataNascimento.length() == 8) {
                    dataFormatada = dataNascimento.substring(0, 2) + "/" + 
                                   dataNascimento.substring(2, 4) + "/" + 
                                   dataNascimento.substring(4, 8);
                }
                aluno.setDataNascimento(dataFormatada);
                
                if (gerenciador.atualizarAluno(aluno)) {
                    atualizarTabela();
                    limparCampos();
                    JOptionPane.showMessageDialog(this, "Aluno atualizado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao atualizar aluno: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void removerAluno() {
        try {
            int linhaSelecionada = tabelaAlunos.getSelectedRow();
            if (linhaSelecionada == -1) {
                JOptionPane.showMessageDialog(this, "Selecione um aluno para remover!", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            int confirmacao = JOptionPane.showConfirmDialog(this, "Tem certeza que deseja remover este aluno?", 
                    "Confirmar Remoção", JOptionPane.YES_NO_OPTION);
            
            if (confirmacao == JOptionPane.YES_OPTION) {
                int id = (int) modeloTabela.getValueAt(linhaSelecionada, 0);
                if (gerenciador.removerAluno(id)) {
                    atualizarTabela();
                    limparCampos();
                    JOptionPane.showMessageDialog(this, "Aluno removido com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao remover aluno: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void limparCampos() {
        txtNome.setText("");
        txtCpf.setText("");
        txtEmail.setText("");
        txtTelefone.setText("");
        txtDataNascimento.setText("");
        tabelaAlunos.clearSelection();
    }
    
    private void carregarDadosSelecionados() {
        int linhaSelecionada = tabelaAlunos.getSelectedRow();
        if (linhaSelecionada != -1) {
            txtNome.setText(modeloTabela.getValueAt(linhaSelecionada, 1).toString());
            txtCpf.setText(modeloTabela.getValueAt(linhaSelecionada, 2).toString());
            txtEmail.setText(modeloTabela.getValueAt(linhaSelecionada, 3).toString());
            txtTelefone.setText(modeloTabela.getValueAt(linhaSelecionada, 4).toString());
            txtDataNascimento.setText(modeloTabela.getValueAt(linhaSelecionada, 5).toString());
        }
    }
    
    private void atualizarTabela() {
        atualizarTabela(gerenciador.listarTodosAlunos());
    }
    
    private void atualizarTabela(List<Aluno> alunos) {
        modeloTabela.setRowCount(0);
        for (Aluno aluno : alunos) {
            Object[] linha = {
                aluno.getId(),
                aluno.getNome(),
                aluno.getCpf(),
                aluno.getEmail(),
                aluno.getTelefone(),
                aluno.getDataNascimento() != null ? aluno.getDataNascimento() : ""
            };
            modeloTabela.addRow(linha);
        }
        
        // Atualizar título com total de alunos
        setTitle("Sistema de Cadastro de Alunos - Total: " + alunos.size() + " aluno(s)");
    }    
}
