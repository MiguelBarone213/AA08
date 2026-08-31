package AAH;
import javax.swing.*;

public class main {
    public static void main(String[] args) {
     

        System.out.print("Digite o salário atual do funcionário: R$ ");
        String input = JOptionPane.showInputDialog(args);
        double salario = Integer.parseInt(input);

        String inputa = JOptionPane.showInputDialog(args);
        int codigo = Integer.parseInt(inputa);

        double percentualAumento = 0.0;
        String cargo = "";

      
        switch (codigo) {
            case 101:
                cargo = "Administrador";
                percentualAumento = 0.80;
                break;
            case 102:
                cargo = "Engenheiro";
                percentualAumento = 0.65;
                break;
            case 103:
                cargo = "Médico";
                percentualAumento = 0.60;
                break;
            case 104:
                cargo = "Outro cargo";
                percentualAumento = 0.55;
                break;
            default:
                System.out.println("Código inválido! O cálculo será feito como 'Outro cargo' (55%).");
                cargo = "Outro cargo";
                percentualAumento = 0.55;
                break;
        }

       
        double valorAumento = salario * percentualAumento;
        double novoSalario = salario + valorAumento;

    
        JOptionPane.showMessageDialog(null,"\n--- Resumo do Reajuste ---");
        JOptionPane.showMessageDialog(null, cargo);
        JOptionPane.showMessageDialog(null, (percentualAumento * 100));
        JOptionPane.showMessageDialog(null, valorAumento);
        JOptionPane.showMessageDialog(null, novoSalario);

      
    }
}