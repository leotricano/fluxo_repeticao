/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package br.senac.fluxorepeticao;

import java.util.Scanner;

/**
 *
 * @author Leonardo
 */
public class FluxoRepeticao {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        CinquentaValores();
    }
    static void CinquentaValores(){
        Scanner scan = new Scanner(System.in);
        double somaPositivo = 0d;
        double quantidadeNegativo = 0d;
        double numero = 0d;  
        
        for (int i=0; i <=50; i++){
            System.out.println("Digite um numero: ");
            numero = scan.nextDouble();
            if(numero < 0){
                System.out.printf("O numero %.2f é negativo \n", numero);
                quantidadeNegativo++;
            }else{
                System.out.printf("O numero %.2f é positivo \n", numero );
                somaPositivo = somaPositivo + numero;
                
            }
                        
        }
        System.out.printf("Soma dos numeros positivos: %.2f\n", somaPositivo);
        System.out.printf("Quantidade de numeros negativos inseridos: %.2f\n", quantidadeNegativo);
    }
    
}
