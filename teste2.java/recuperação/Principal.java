Import javax.swing.JOptionPane;

public class Principal {
    public Principal() { 
        //corpo do construdor
    }
  
    public static void main(String[] args)
    
     {
        // Declaração de variáveis
        int opcao;

        // Entrada e conversão de dados
        opcao = Integer.parseInt(JOptionPane.showInputDialog("Entre com o código do produto"));
        // Processamento de dados
        switch (opcao) {
            // casos do switch
            case 100:
                JOptionPane.showMessageDialog(null, "O produto selecionado é Lápis preto n.2.");
                break;

            case 150:
                JOptionPane.showMessageDialog(null, "O produto selecionado é Borracha branca.");
                break;

            case 200:
                JOptionPane.showMessageDialog(null, "O produto selecionado é Caneta Azul.");
                break;

            case 230:
                JOptionPane.showMessageDialog(null, "O produto selecionado é Caneta vermelha.");
                break;

            case 256:
                JOptionPane.showMessageDialog(null, "O produto selecionado é Giz de cera 12 unid.");
                break;

            case 300:
                JOptionPane.showMessageDialog(null, "O produto selecionado é Resma de sulfite A4.");
                break;

            case 310:
                JOptionPane.showMessageDialog(null, "O produto selecionado é Estojo escolar verde.");
                break;

            case 400:
                JOptionPane.showMessageDialog(null, "O produto selecionado é Caderno brochura 50 fls.");
                break;

            case 470:
                JOptionPane.showMessageDialog(null, "O produto selecionado é Caderno universitário 100 fls.");
                break;

            case 500:
                JOptionPane.showMessageDialog(null, "O produto selecionado é Caderno brochura 50 fls.");
                break;
            
            default:
                JOptionPane.showMessageDialog(null, "Produto não cadastrado!");
                break;
        }
    }   
}
    
    