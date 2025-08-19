import java.text.DecimalFormat;
import java.util.Scanner;
import javax.swing.JOptionPane;

public class SistemaDesconto {
    public static void main (String[] args) {
        Scanner leitor = new Scanner (System.in);
        double valorfinal;
        double vlcompra;
        vlcompra=Double.parseDouble(JOptionPane.showInputDialog("Digite o valor da compra"));

        if (vlcompra >= 300)
        {
            valorfinal = vlcompra * (1 - 0.15); 
        }
        else
        {
            if (vlcompra < 300 && vlcompra >= 200)
            {
                valorfinal = vlcompra * (1 - 0.10);
            }
            else
            {
                valorfinal = vlcompra * (1 - 0.05);
            }
        }
        
        JOptionPane.showMessageDialog(null,"Valor Total da Compra com Desconto e: " + valorfinal);
    } // fim do if

}  //fin da class
