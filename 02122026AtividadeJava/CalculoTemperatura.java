package ConversorTemperatura;

import javax.swing.*;

import java.awt.*;

public class CalculoTemperatura extends JFrame {
    private JLabel celsius,  fahrenheit, kelvin, kemc, kemf, cemf, cemk, femc, femk;
    private JTextField txtcelparak, txtfahparak, txtklparac, txtfahparac, txtcelparaf, txtklparaf;
    private JButton converterK, converterC, converterF;

    public CalculoTemperatura(){
        setTitle("Conversor de Temperatura");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500,250);
        setLocationRelativeTo(null);

        JPanel painel = new JPanel(new GridLayout(10, 4, 20,20));

        painel.setBorder(BorderFactory.createEmptyBorder(15,15,15,15));

        JPanel container = new JPanel(new FlowLayout());

        celsius = new JLabel("Digite a temperatura em Celsius: ");
        fahrenheit = new JLabel("Digite a temperatura em Fahrenheit: ");
        kelvin = new JLabel("Digite a temperatura em Kelvin: ");
        kemf = new JLabel("Fahrenheit para Kelvin");
        kemc = new JLabel("Celsius para Kelvin");
        cemf = new JLabel("Fahrenheit para Celsius");
        cemk = new JLabel("Kelvin para Celsius");
        femc = new JLabel("Celsius para Fahrenheit");
        femk = new JLabel("Kelvin para Fahrenheit");

        txtcelparak = new JTextField(8);
        txtfahparak = new JTextField(8);

        txtklparac = new JTextField(8);
        txtfahparac = new JTextField(8);

        txtcelparaf = new JTextField(8);
        txtklparaf = new JTextField(8);

        converterK = new JButton("Converter para Kelvin");
        converterC = new JButton("Converter para Celsius");
        converterF = new JButton("Converter para Fahrenheit");




        container.add(painel);

        add(container);

        converterK.addActionListener(e -> {
            converterKelvin();
        });

        converterC.addActionListener(e -> {
            converterCelsius();
        });


        converterF.addActionListener(e -> {
            converterFahrenheit();
        });
        setVisible(true);
    }
    public void converterKelvin () {
        double C = Double.parseDouble(txtcel.getText().trim().replace("," , "."));
        double F = Double.parseDouble(txtfah.getText().trim().replace("," , "."));

        double Cparak = C + 273;
        double Fparak = ((F-32)/1.8) + 273;

        kemc.setText(" " + Cparak);
        kemf.setText(" " + Fparak);
    }

    public void converterCelsius(){
        double F = Double.parseDouble(txtfah.getText().trim().replace("," , "."));
        double K = Double.parseDouble(txtkl.getText().trim().replace("," , "."));

        double Fparac = (F-32)/1.8;
        double Kparac = K - 273;

        cemf.setText(" " +Fparac);
        cemk.setText(" " +Kparac);
    }

    public void converterFahrenheit(){
        double C = Double.parseDouble(txtcel.getText().trim().replace("," , "."));
        double K = Double.parseDouble(txtkl.getText().trim().replace(","  , "."));

        double Cparaf = (C*1.8) +32;
        double Kparaf = (K - 273) *1.8 +32;

        femc.setText(" " +Cparaf);
        femk.setText(" " +Kparaf);
    }


}
