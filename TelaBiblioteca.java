import javax.swing.*;
import java.awt.*;

public class TelaBiblioteca extends JFrame {

   private final Biblioteca biblioteca;

   // Aba Livros
   private JTextField txtCodigo, txtTitulo, txtAutor, txtAno;
   private JTextField txtPesquisa, txtCodigoRemover;
   private JTextArea areaLivros;
   private JLabel lblContador;

   // Aba Usuarios
   private JTextField txtCodUsuario, txtNomeUsuario, txtTelUsuario;
   private JTextArea areaUsuarios;

   // Aba Emprestimos
   private JTextField txtCodEmprestimoLivro, txtCodEmprestimoUser;
   private JTextField txtCodDevolucao;
   private JTextArea areaEmprestimos;

   public TelaBiblioteca() {
       biblioteca = new Biblioteca();

       setTitle("Sistema Gerencial de Biblioteca");
       setSize(780, 560);
       setLocationRelativeTo(null);
       setDefaultCloseOperation(EXIT_ON_CLOSE);

      JTabbedPane abas = new JTabbedPane();
      abas.add("Livros", criarPainelLivros());
      abas.add("Usuarios", criarPainelUsuarios());
      abas.add("Emprestimos", criarPainelEmprestimos());

      add(abas);

      atualizarContador();
      atualizarListagemUsuarios();
   }

   // ---------- PAINEL LIVROS ----------
   private JPanel criarPainelLivros() {
      JPanel topo = new JPanel(new GridLayout(6, 2, 8, 6));
      topo.setBorder(BorderFactory.createEmptyBorder(10,10,5,10));

      topo.add(new JLabel("Codigo"));
      txtCodigo = new JTextField(); topo.add(txtCodigo);

      topo.add(new JLabel("Titulo"));
      txtTitulo = new JTextField(); topo.add(txtTitulo);

      topo.add(new JLabel("Autor"));
      txtAutor = new JTextField(); topo.add(txtAutor);

      topo.add(new JLabel("Ano"));
      txtAno = new JTextField(); topo.add(txtAno);

      JButton btnCadastrar = new JButton("Cadastrar Livro");
      btnCadastrar.addActionListener(e -> cadastrarLivro());
      topo.add(btnCadastrar);

      JButton btnLimpar = new JButton("Limpar Formulario");
      btnLimpar.addActionListener(e -> limparCampos());
      topo.add(btnLimpar);

      // Pesquisa
      JPanel meio = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 5));
      meio.add(new JLabel("Pesquisar titulo:"));
      txtPesquisa = new JTextField(18);
      meio.add(txtPesquisa);
      JButton btnPesquisar = new JButton("Pesquisar");
      btnPesquisar.addActionListener(e -> pesquisarLivro());
      meio.add(btnPesquisar);

      // Remocao
      JPanel remocao = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 5));
      remocao.add(new JLabel("Codigo para remover:"));
      txtCodigoRemover = new JTextField(8);
      remocao.add(txtCodigoRemover);
      JButton btnRemover = new JButton("Remover Livro");
      btnRemover.addActionListener(e -> removerLivro());
      remocao.add(btnRemover);

      JButton btnListar = new JButton("Listar Todos");
      btnListar.addActionListener(e -> listarLivros());
      remocao.add(btnListar);

      // Contador
      lblContador = new JLabel("Total de livros cadastrados: 0");

      // Area de texto
      areaLivros = new JTextArea(10, 60);
      areaLivros.setEditable(false);
      JScrollPane scroll = new JScrollPane(areaLivros);

      JPanel norte = new JPanel(new BorderLayout());
      norte.add(topo, BorderLayout.NORTH);
      norte.add(meio, BorderLayout.CENTER);

      JPanel sul = new JPanel(new BorderLayout());
      sul.add(remocao, BorderLayout.NORTH);
      sul.add(lblContador, BorderLayout.SOUTH);

      JPanel painel = new JPanel(new BorderLayout());
      painel.add(norte, BorderLayout.NORTH);
      painel.add(scroll, BorderLayout.CENTER);
      painel.add(sul, BorderLayout.SOUTH);

      return painel;
   }

   // ---------- PAINEL USUARIOS ----------
   private JPanel criarPainelUsuarios() {
      JPanel form = new JPanel(new GridLayout(4, 2, 8, 6));
      form.setBorder(BorderFactory.createEmptyBorder(10,10,5,10));

      form.add(new JLabel("Codigo"));
      txtCodUsuario = new JTextField(); form.add(txtCodUsuario);

      form.add(new JLabel("Nome"));
      txtNomeUsuario = new JTextField(); form.add(txtNomeUsuario);

      form.add(new JLabel("Telefone"));
      txtTelUsuario = new JTextField(); form.add(txtTelUsuario);

      JButton btnCadUser = new JButton("Cadastrar Usuario");
      btnCadUser.addActionListener(e -> cadastrarUsuario());
      form.add(btnCadUser);

      areaUsuarios = new JTextArea(12, 50);
      areaUsuarios.setEditable(false);
      JScrollPane scroll = new JScrollPane(areaUsuarios);

      JPanel painel = new JPanel(new BorderLayout());
      painel.add(form, BorderLayout.NORTH);
      painel.add(scroll, BorderLayout.CENTER);

      return painel;
   }

   // ---------- PAINEL EMPRESTIMOS ----------
   private JPanel criarPainelEmprestimos() {
      JPanel topo = new JPanel(new GridLayout(4, 2, 8, 6));
      topo.setBorder(BorderFactory.createEmptyBorder(10,10,5,10));

      topo.add(new JLabel("Codigo do Livro:"));
      txtCodEmprestimoLivro = new JTextField(); topo.add(txtCodEmprestimoLivro);

      topo.add(new JLabel("Codigo do Usuario:"));
      txtCodEmprestimoUser = new JTextField(); topo.add(txtCodEmprestimoUser);

      JButton btnEmprestar = new JButton("Realizar Emprestimo");
      btnEmprestar.addActionListener(e -> realizarEmprestimo());
      topo.add(btnEmprestar);

      JButton btnRelatorio = new JButton("Relatorio de Emprestimos");
      btnRelatorio.addActionListener(e -> listarEmprestimos());
      topo.add(btnRelatorio);

      JPanel meio = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 5));
      meio.add(new JLabel("Codigo do Livro para devolver:"));
      txtCodDevolucao = new JTextField(10);
      meio.add(txtCodDevolucao);
      JButton btnDevolver = new JButton("Devolver Livro");
      btnDevolver.addActionListener(e -> devolverLivro());
      meio.add(btnDevolver);

      areaEmprestimos = new JTextArea(10, 60);
      areaEmprestimos.setEditable(false);
      JScrollPane scroll = new JScrollPane(areaEmprestimos);

      JPanel painel = new JPanel(new BorderLayout());
      painel.add(topo, BorderLayout.NORTH);
      painel.add(meio, BorderLayout.CENTER);
      painel.add(scroll, BorderLayout.SOUTH);

      return painel;
   }

   // ---------- METODOS LIVROS ----------
   private void cadastrarLivro() {
      try {
         int codigo = Integer.parseInt(txtCodigo.getText());
         String titulo = txtTitulo.getText().trim();
         String autor = txtAutor.getText().trim();
         int ano = Integer.parseInt(txtAno.getText());

         if (titulo.isEmpty() || autor.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos!");
            return;
         }

         Livro livro = new Livro(codigo, titulo, autor, ano);
         biblioteca.adicionarLivro(livro);

         JOptionPane.showMessageDialog(this, "Livro cadastrado com sucesso!");
         limparCampos();
         atualizarContador();
      } catch (NumberFormatException ex) {
         JOptionPane.showMessageDialog(this, "Codigo e Ano devem ser numeros!");
      }
   }

   private void listarLivros() {
      areaLivros.setText("");
      for (Livro l : biblioteca.getLivros()) {
         areaLivros.append(l + "\n");
      }
   }

   private void pesquisarLivro() {
      String termo = txtPesquisa.getText().trim();
      areaLivros.setText("");
      java.util.ArrayList<Livro> resultado = biblioteca.pesquisarPorTitulo(termo);
      if (resultado.isEmpty()) {
         areaLivros.append("Nenhum livro encontrado.");
      } else {
         for (Livro l : resultado) {
            areaLivros.append(l + "\n");
         }
      }
   }

   private void removerLivro() {
      try {
         int codigo = Integer.parseInt(txtCodigoRemover.getText());

         if (biblioteca.isLivroEmprestado(codigo)) {
            JOptionPane.showMessageDialog(this, "Livro esta emprestado e nao pode ser removido!");
            return;
         }

         if (biblioteca.removerLivro(codigo)) {
            JOptionPane.showMessageDialog(this, "Livro removido!");
            listarLivros();
            atualizarContador();
         } else {
            JOptionPane.showMessageDialog(this, "Livro nao encontrado!");
         }
      } catch (NumberFormatException ex) {
         JOptionPane.showMessageDialog(this, "Digite um codigo valido!");
      }
   }

   private void limparCampos() {
      txtCodigo.setText("");
      txtTitulo.setText("");
      txtAutor.setText("");
      txtAno.setText("");
   }

   private void atualizarContador() {
      lblContador.setText("Total de livros cadastrados: " + biblioteca.getQuantidadeLivros());
   }

   // ---------- METODOS USUARIOS ----------
   private void cadastrarUsuario() {
      try {
         int codigo = Integer.parseInt(txtCodUsuario.getText());
         String nome = txtNomeUsuario.getText().trim();
         String telefone = txtTelUsuario.getText().trim();

         if (nome.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha o nome do usuario!");
            return;
         }

         Usuario u = new Usuario(codigo, nome, telefone);
         biblioteca.adicionarUsuario(u);

         JOptionPane.showMessageDialog(this, "Usuario cadastrado com sucesso!");
         txtCodUsuario.setText("");
         txtNomeUsuario.setText("");
         txtTelUsuario.setText("");
         atualizarListagemUsuarios();
      } catch (NumberFormatException ex) {
         JOptionPane.showMessageDialog(this, "Codigo deve ser numero!");
      }
   }

   private void atualizarListagemUsuarios() {
      areaUsuarios.setText("");
      for (Usuario u : biblioteca.getUsuarios()) {
         areaUsuarios.append(u + "\n");
      }
   }

   // ---------- METODOS EMPRESTIMOS ----------
   private void realizarEmprestimo() {
      try {
         int codLivro = Integer.parseInt(txtCodEmprestimoLivro.getText());
         int codUser = Integer.parseInt(txtCodEmprestimoUser.getText());

         Livro livro = biblioteca.buscarLivroPorCodigo(codLivro);
         Usuario usuario = biblioteca.buscarUsuarioPorCodigo(codUser);

         if (livro == null) {
            JOptionPane.showMessageDialog(this, "Livro nao encontrado!");
            return;
         }
         if (usuario == null) {
            JOptionPane.showMessageDialog(this, "Usuario nao encontrado!");
            return;
         }

         String msg = biblioteca.emprestarLivro(livro, usuario);
         JOptionPane.showMessageDialog(this, msg);

         txtCodEmprestimoLivro.setText("");
         txtCodEmprestimoUser.setText("");

      } catch (NumberFormatException ex) {
         JOptionPane.showMessageDialog(this, "Digite codigos numericos validos!");
      }
   }

   private void devolverLivro() {
      try {
         int codLivro = Integer.parseInt(txtCodDevolucao.getText());
         if (biblioteca.devolverLivro(codLivro)) {
            JOptionPane.showMessageDialog(this, "Livro devolvido com sucesso!");
            txtCodDevolucao.setText("");
         } else {
            JOptionPane.showMessageDialog(this, "Livro nao encontrado nos emprestimos!");
         }
      } catch (NumberFormatException ex) {
         JOptionPane.showMessageDialog(this, "Digite um codigo valido!");
      }
   }

   private void listarEmprestimos() {
      areaEmprestimos.setText("");
      java.util.ArrayList<Emprestimo> lista = biblioteca.getEmprestimos();
      if (lista.isEmpty()) {
         areaEmprestimos.append("Nenhum emprestimo ativo.");
      } else {
         for (Emprestimo e : lista) {
            areaEmprestimos.append(e + "\n");
         }
      }
   }
}
