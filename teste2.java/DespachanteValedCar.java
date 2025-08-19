import javax.swing.JOptionPane;

public class DespachanteValedCar2 {
    // Projeto que identifica o mês do ano através do switch/case
    public static void main (String[] args) {
        int mes;
        // Solicita ao usuário que digite o número do mês
        String mesStr = JOptionPane.showInputDialog(null, "Digite o número do mês");
        // Convertendo a entrada para um número inteiro
        mes = Integer.parseInt(mesStr);
        
        switch (mes) {
            case 1:
                JOptionPane.showMessageDialog(null, "Você digitou " + mes + ". Mês de Janeiro");
                break;
            case 2:
                JOptionPane.showMessageDialog(null, "Você digitou " + mes + ". Mês de Fevereiro");
                break;
            case 3:
                JOptionPane.showMessageDialog(null, "Você digitou " + mes + ". Mês de Março");
                break;
            case 4:
                JOptionPane.showMessageDialog(null, "Você digitou " + mes + ". Mês de Abril");
                break;
            case 5:
                JOptionPane.showMessageDialog(null, "Você digitou " + mes + ". Mês de Maio");
                break;
            case 6:
                JOptionPane.showMessageDialog(null, "Você digitou " + mes + ". Mês de Junho");
                break;
            case 7:
                JOptionPane.showMessageDialog(null, "Você digitou " + mes + ". Mês de Julho");
                break;
            case 8:
                JOptionPane.showMessageDialog(null, "Você digitou " + mes + ". Mês de Agosto");
                break;
            case 9:
                JOptionPane.showMessageDialog(null, "Você digitou " + mes + ". Mês de Setembro");
                break;
            case 10:
                JOptionPane.showMessageDialog(null, "Você digitou " + mes + ". Mês de Outubro");
                break;
            case 11:
                JOptionPane.showMessageDialog(null, "Você digitou " + mes + ". Mês de Novembro");
                break;
            case 12:
                JOptionPane.showMessageDialog(null, "Você digitou " + mes + ". Mês de Dezembro");
                break;
            default:
                JOptionPane.showMessageDialog(null, "Mês Inválido!!");
                break;
        }
    }
}


