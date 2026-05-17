import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;

public class Lista_de_Notas {

    private Pilha minhaPilha;
    private int capacity; 
    private int totalAlunos = 0; // Contador para exibir no menu

    public Lista_de_Notas() {

        // Solicitando a Lista de n Alunos
        String leitura = JOptionPane.showInputDialog(null, "Informe a quantidade de Alunos (n): ", JOptionPane.QUESTION_MESSAGE);
        if (leitura == null)
            return;

        capacity = Integer.parseInt(leitura);
        minhaPilha = new Pilha(capacity);

        int opcao = 0;
        do {
            // Linha da Pilha usando o contador integrado
            String menu = " ------- SISTEMA DE NOTAS ------- \n"
                        + "Pilha: " + totalAlunos + "/" + capacity + "\n"
                        + "1. Alimentar pilha (Push) \n"
                        + "2. Exibir lista / Esvaziar (Pop) \n"
                        + "3. Sair ";
            
            String leituraOpcao = JOptionPane.showInputDialog(null, menu, "Menu Principal", JOptionPane.QUESTION_MESSAGE);
            if (leituraOpcao == null)
                break;
            opcao = Integer.parseInt(leituraOpcao);

            switch (opcao) {
                case 1:
                    alimentarPilha();
                    break;
                case 2:
                    exibirSituacaoFinal();
                    break;
            }
        } while (opcao != 3);
    }

    // Método para alimentar a pilha (Push)
    public void alimentarPilha() {
        
        if (!minhaPilha.isFull()) {

            JTextField campoNome = new JTextField();
            JTextField campoMatematica = new JTextField();
            JTextField campoPortugues = new JTextField();
            JTextField campoGeografia = new JTextField();
            JTextField campoHistoria = new JTextField();
            JTextField campoCiencia = new JTextField();

            Object[] formulario = {
                "Nome do Aluno:", campoNome,
                "Nota Matemática:", campoMatematica,
                "Nota Português:", campoPortugues,
                "Nota Geografia:", campoGeografia,
                "Nota História:", campoHistoria,
                "Nota Ciência:", campoCiencia
            };

            int resultado = JOptionPane.showConfirmDialog(null, formulario, "Novo Aluno", JOptionPane.OK_CANCEL_OPTION);

            if (resultado == JOptionPane.OK_OPTION) {
                Aluno novo = new Aluno();

                novo.setNome(campoNome.getText());
                novo.setMatematica(Double.parseDouble(campoMatematica.getText()));
                novo.setPortugues(Double.parseDouble(campoPortugues.getText()));
                novo.setGeografia(Double.parseDouble(campoGeografia.getText()));
                novo.setHistoria(Double.parseDouble(campoHistoria.getText()));
                novo.setCiencia(Double.parseDouble(campoCiencia.getText()));

                minhaPilha.push(novo);
                totalAlunos++; // Incrementa o contador do menu quando um aluno entra
            }
        } else {
            JOptionPane.showMessageDialog(null, "Pilha cheia! Não é possível adicionar mais alunos.", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Método para exibir a situação final dos alunos (Pop)
    public void exibirSituacaoFinal() {

        if (minhaPilha.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Pilha vazia! Não há alunos para exibir.", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String[] colunas = {"Nome", "Notas", "Média", "Situação"};
        Object[][] dados = new Object[capacity][4];
        int linha = 0;

        while (!minhaPilha.isEmpty()) {
            Aluno atual = (Aluno) minhaPilha.pop(); 

            dados[linha][0] = atual.getNome();        
            dados[linha][1] = atual.getMatematica() + " | " + atual.getPortugues() + " | " + atual.getGeografia() + " | " + atual.getHistoria() + " | " + atual.getCiencia();
            dados[linha][2] = String.format("%.2f", atual.calcularMedia());
            dados[linha][3] = atual.verificarAprovacao();

            linha++;
        }

        totalAlunos = 0;

        JTable tabelaResultados = new JTable(dados, colunas);
        JScrollPane scrollPane = new JScrollPane(tabelaResultados);
        scrollPane.setPreferredSize(new java.awt.Dimension(500, 200));
        JOptionPane.showMessageDialog(null, scrollPane, "Resultado Final das Notas dos Alunos (Processada via POP)", JOptionPane.PLAIN_MESSAGE);
    }

    public static void main(String[] args) {
        new Lista_de_Notas();
    }
}