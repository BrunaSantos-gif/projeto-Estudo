import javax.swing.JOptionPane;


public class DespachanteValedCar2 {
    //Projeto que indentifica o mes do ano atraves do switch/case
    public static void(String[] args) {
        int mes;
        mes=Integer.parseInt(JOptionPane.showMessageDialog(" Digite o numero do mês "));
        switch (mes) {
            case 1:
            JOptionPane.showMessageDialog(null, " Voce digitou"+ mes+" Mes de Janeiro");
                break;
            case 2:
            JOptionPane.showMessageDialog(null, " Voce digitou"+ mes+ "Mes de Fevereiro");
               break;
            case 3:
            JOptionPane.showMessadeDialog(null, " Voce digitou"+ mes+ " Mes de Maio");
               break;
            case 4:
            JOptionPane.showMassageDialog( null, "Voce digitou"+ mes+ "Mes de Abril");
                break;
            JOptionPane.showMaessageDialog(null, " Voce digitou"+ mes+ " Mes de Março");
                break;
            JOptionPane.showMessageDialog(null, " Voce digitou"+ mes+ "Mes de Junho");
                break;
            JOptionPane.showMassageDialog(null, " Voce digitou"+ mes+ " Mes de Julho");
                break;
            JOptionPane.showMessageDialog(null, " Voce digitou"+ mes+ " Mes de Agosto");
                 break;
            JOptionPane.showMessageDialog(null, " Voce digitou"+ mes+ " Mes de Setembro");
                 break;
            JOptionPane.showMessageDialog(null, " Voce digitou"+ mes+ " Mes de Outubro");
                break;
            JOptionPane.showMessageDialog(null, " Voce digitou"+ mes+ "Mes de Novembro");
                break;
            JOptionPane.showMessageDialog(null, " Voce digitou"+ mes+ "Mes de Dezembro");
                break;

            default: 
            JOptionPane.showMessageDialog(null, "Mes Invalido!!")
                break;
        }
    }
    
}
