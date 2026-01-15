import java.util.Scanner;
public class SacarElRadio{
public static void main (String[] args){

    Scanner scanner =new Scanner(System.in);
    final double PI = 3.1416;
double radio,resultado;
 
System.out.println("Escribe el  radio");
  radio = scanner.nextFloat();
 resultado= PI*(radio*radio);
  System.out.println("El resultado es"+resultado);
}}