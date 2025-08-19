
import javax.swing.JOptionPane;
public class SelecioneCaso {
    public static void main( String[] args) {
        // TODO Auto-generated method stub
        int dia;
        String m;
        dia = Integer.parseInt(JOptionPane.showInputDialog("Entre com um numero de 1 a 7"));  
     

switch (dia) {
case 1:
m = "Domingo" ;
break;
case 2:
m = "Segunda" ;
break;
case 3:
m = "Terça" ;
break;
case 4:
m = "Quarta" ;
break;
case 5:
m = "Quinta" ;
break;
case 6:
m = "Sexta" ;
break;
case 7:
m = "Sabado" ;
break;

default:
m = "Diua Inválido" ;
break;
    } 
    JOptionPane.showMessageDialog(null, "O dia escolhido foi: "+m);
}
}