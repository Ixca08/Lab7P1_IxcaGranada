
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Unitec
 */
public class Main
{

    
    public static void main(String[] args) 
    {
        Scanner entrada = new Scanner(System.in);
        char opcion;
        
        do {
            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Estacion Metereologica");
            System.out.println("2. Combritz");
            System.out.println("3. Treasure Hunt");
            System.out.println("S. Salir");
            System.out.print("Elige una opción: ");
            
            opcion = Character.toUpperCase(entrada.next().charAt(0));
            
            switch (opcion) {
                case '1':
                    System.out.println(" Estacion meteorológica de Tegucigalpa");
                    Estacion.Ejecutar();
                    break;
                
                case '2':
                    System.out.println("Combritz");
                    Combitriz.ejecutar();
                    break;
                
                case '3':
                    System.out.println("Treasure Hunt");
                    TreasureHunt.ejecutar();
                    break;
                
                case 'S':
                    System.out.println("Saliendo...");
                    break;
                
                default:
                    System.out.println("Opción no válida");
                    break;
            }
        } while (opcion != 'S');    
    }
    
}
