package IMC;

import javax.swing.*;
import java.awt.*;

public class ImcUsuario extends JFrame{
    private JLabel peso, altura, imc, analise;
    private JTextField txtpeso, txtaltura;
    private JButton calcularimc;

    public ImcUsuario (){
        setTitle("Calculadora de IMC");
        setSize(500,250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel painel = new JPanel(new GridLayout(5,2,15,15));

        painel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        JPanel container = new JPanel(new FlowLayout());

        peso = new JLabel("Digite o seu peso: ");
        altura = new JLabel("Digite a sua altura: ");
        imc = new JLabel("IMC: ");
        analise = new JLabel(" ");

        txtaltura = new JTextField(5);
        txtpeso = new JTextField(5);

        calcularimc = new JButton("Calcular IMC");

        painel.add(peso);
        painel.add(txtpeso);

        painel.add(altura);
        painel.add(txtaltura);

        painel.add(calcularimc);

        painel.add(imc);

        painel.add(analise);

        container.add(painel);

        add(container);

        painel.setBackground(Color.decode("#0B0F19"));
        container.setBackground(Color.decode("#0B0F19"));

        calcularimc.setBackground(Color.decode("#14B8A6"));
        calcularimc.setForeground(Color.decode("#042F2E"));

        peso.setForeground(Color.decode("#F8FAFC"));
        altura.setForeground(Color.decode("#F8FAFC"));
        imc.setForeground(Color.decode("#F8FAFC"));
        analise.setForeground(Color.decode("#F8FAFC"));

        txtpeso.setBackground(Color.decode("#1E293B"));
        txtaltura.setBackground(Color.decode("#1E293B"));

        txtaltura.setForeground(Color.decode("#F8FAFC"));
        txtpeso.setForeground(Color.decode("#F8FAFC"));

        calcularimc.addActionListener(e -> {
            calcularImc();
        });
        setVisible(true);
    }

    public void calcularImc(){
        double p = Double.parseDouble(txtpeso.getText().trim().replace("," , "."));
        double a = Double.parseDouble(txtaltura.getText().trim().replace("," , "."));

        double IMC = p/(a*a);

        if (IMC <18){
            analise.setText("Você está abaixo do peso");
        }
        if (IMC > 18.5 && IMC< 24.99){
            analise.setText("Você está no peso ideal");
        }

        if (IMC >25){
            analise.setText("Você está acima do peso");
        }
    }
}
