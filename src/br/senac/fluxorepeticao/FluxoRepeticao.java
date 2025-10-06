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
        //CinquentaValores();
        //DescontoDeAcordoComValor();
        NumerosPares();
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
    
    static void DescontoDeAcordoComValor(){
        Scanner scan = new Scanner(System.in);
        double valor, desconto, valorPagar, lojaArrecada = 0d;
        String nome;
        for(int i = 0; i <= 10; i++){
        System.out.println("Digite seu nome");
        nome = scan.nextLine();
        
        System.out.println("Digite o valor da compra: ");
        valor = scan.nextDouble();
        scan.nextLine();
        
        if(valor >= 250){
            System.out.println("Olá, " + nome);
            System.out.println("Seu desconto é de 20%");
            desconto = valor * 0.20d;
            valorPagar = valor - desconto;
            System.out.printf("Desconto de %.2f \n", desconto);
            System.out.printf("Valor a pagar é de %.2f \n", valorPagar);
            lojaArrecada = lojaArrecada + valorPagar;
        }else{
            System.out.println("Olá, " + nome);
            System.out.println("Seu desconto é de 15%");
            desconto = valor * 0.15d;
            valorPagar = valor - desconto;
            System.out.printf("Desconto de %.2f: \n", desconto);
            System.out.printf("Valor a pagar é de %.2f: \n", valorPagar);
            lojaArrecada = lojaArrecada + valorPagar;
        }
            
        }
        System.out.printf("A loja arrecadou %.2f \n: ", lojaArrecada);
    }
    
    /*Elabore um programa que imprima todos os números pares 
compreendidos entre 85 e 907. O algoritmo deve também calcular e mostrar a 
soma desses valores */
    
    static void NumerosPares(){
        int somaPar, par = 0;
        
        for(int i = 85; i<=907; i++){
            if(i % 2 == 0){
            par = i;
            System.out.println("Numero par" + par);
            }else{
               
            }
            
        }
        somaPar = par + par;
        System.out.println("Soma dos pares é " + somaPar);
            
    }
}
