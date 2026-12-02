package TipoTriangulo;

import javax.swing.*;
import java.awt.*;

public class TipoTriangulo extends JFrame {
    private JLabel lado1, lado2, lado3, tipo_de_triangulo;
    private JTextField txtlado1, txtlado2, txtlado3;
    private JButton verificar;

    public TipoTriangulo(){
        setTitle("Tipo de Triângulo");
        setSize(500,250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel painel = new JPanel(new GridLayout(5,1,15,15));

        painel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        JPanel container = new JPanel(new FlowLayout());

        lado1 = new JLabel("Lado 1: ");
        lado2 = new JLabel("Lado 2: ");
        lado3 = new JLabel("Lado 3: ");
        tipo_de_triangulo = new JLabel("Tipo de Triângulo: ");

        txtlado1 = new JTextField(5);
        txtlado2= new JTextField(5);
        txtlado3 = new JTextField(5);

        verificar = new JButton("Verificar Tipo");

        painel.add(lado1);
        painel.add(txtlado1);

        painel.add(lado2);
        painel.add(txtlado2);

        painel.add(lado3);
        painel.add(txtlado3);

        painel.add(verificar);

        painel.add(tipo_de_triangulo);

        container.add(painel);

        add(container);


        painel.setBackground(Color.decode("#0B0F19"));
        container.setBackground(Color.decode("#0B0F19"));

        lado1.setForeground(Color.decode("#F8FAFC"));
        lado2.setForeground(Color.decode("#F8FAFC"));
        lado3.setForeground(Color.decode("#F8FAFC"));
        tipo_de_triangulo.setForeground(Color.decode("#F8FAFC"));

        txtlado1.setBackground(Color.decode("#A855F7"));
        txtlado2.setBackground(Color.decode("#A855F7"));
        txtlado3.setBackground(Color.decode("#A855F7"));

        txtlado1.setForeground(Color.decode("#F8FAFC"));
        txtlado2.setForeground(Color.decode("#F8FAFC"));
        txtlado3.setForeground(Color.decode("#F8FAFC"));

        verificar.setBackground(Color.decode("#38BDF8"));
        verificar.setForeground(Color.decode("#F8FAFC"));

        verificar.addActionListener(e -> {
            verifcarTriangulo();
        });
        setVisible(true);

    }

    public void verifcarTriangulo(){
        double Ladoa = Double.parseDouble(txtlado1.getText().trim().replace("," , "."));
        double Ladob = Double.parseDouble(txtlado2.getText().trim().replace("," , "."));
        double Ladoc = Double.parseDouble(txtlado3.getText().trim().replace("," , "."));

        if (Ladoa > Ladob+Ladoc || Ladob> Ladoa+Ladoc || Ladoc > Ladoa+Ladob){
            JOptionPane.showMessageDialog(null,"Essas medidas não formam um triângulo");
            return;
        }else if (Ladoa == Ladob && Ladoa == Ladoc){
            tipo_de_triangulo.setText("É um triângulo  equilatero resenhudo");
        }else if(Ladoa == Ladob || Ladoa == Ladoc){
            tipo_de_triangulo.setText("É um triângulo isóceles");
        }else {
            tipo_de_triangulo.setText("É um triângulo escaleno");
        }

    }

}
