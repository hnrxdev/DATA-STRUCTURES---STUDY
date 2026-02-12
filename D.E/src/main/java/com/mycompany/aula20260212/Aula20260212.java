package com.mycompany.aula20260212;
import java.util.Scanner;

public class Aula20260212 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        int op=4 ; 
        while(op!=0){
            System.out.println("----------------\n"
                    + "\tMENU \n"+"----------------\n"+ "\t1 - Adicionar\n"
                    + "\t2 - Subtrair\n"+ "\t3 - Multiplicar\n"+ "\t4 - Dividir\n"
                    + "\t0 - Sair\n"+ "Digite a opcao desejada:\n");
            op = scan.nextInt();
            switch(op){
                case 1:
                    System.out.println("Somando...\n");
                    break;
                case 2:
                    System.out.println("Subtraindo...\n");
                    break;
                case 3:
                    System.out.println("Multiplicando...\n");
                    break;
                case 4:
                    System.out.println("Dividindo...\n");
                    break;
                case 0:
                    System.out.println("SAINDO...\n");
                    break;
                default:
                    System.out.println("OPCAO INVALIDA.\n");
                    break;
            }
        }
        
        /*int op ; 
        do{
            System.out.println("----------------\n"
                    + "\tMENU \n"
                    +"----------------\n"
                    + "\t1 - Adicionar\n"
                    + "\t2 - Subtrair\n"
                    + "\t3 - Multiplicar\n"
                    + "\t4 - Dividir\n"
                    + "\t0 - Sair\n"
                    + "Digite a opcao desejada:\n");

            op = scan.nextInt();

            switch(op){
                case 1:
                    System.out.println("Somando...\n");
                    break;
                case 2:
                    System.out.println("Subtraindo...\n");
                    break;
                case 3:
                    System.out.println("Multiplicando...\n");
                    break;
                case 4:
                    System.out.println("Dividindo...\n");
                    break;
                case 0:
                    System.out.println("SAINDO...\n");
                    break;
                default:
                    System.out.println("OPCAO INVALIDA.\n");
                    break;
            }
        }while(op!=0);*/
    
    }
}
