/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calculadoraimc;

import javax.swing.JOptionPane;

/**
 *
 * @author renato
 */
public class CalculadoraIMC {

    public static void main(String[] args) {
        float peso;
        float altura;
        String dados;
        
        // entrada de dados
        dados = JOptionPane.showInputDialog("Digite o seu peso (em KG): ");
        peso = Float.parseFloat(dados);
        dados = JOptionPane.showInputDialog("Digite a sua altura (em CM): ");
        altura = Float.parseFloat(dados);
        
        // cálculo IMC
        float IMC = peso / (altura * altura);
        
        JOptionPane.showMessageDialog(null, "O seu IMC é: " + IMC + "kg/m2");
        
    }
}
