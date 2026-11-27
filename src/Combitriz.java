
import java.util.Random;
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Unitec
 */
public class Combitriz 
{
    static Scanner leer = new Scanner(System.in);
    static Random rnd = new Random();

    public static void ejecutar()
    {
        System.out.println("Ingrese el tamaño de la matriz (4 y 9): ");
        int size = leerEnteros("Error ingrese un numero entero",leer,4,9);
        
        int[][] matriz = GenerarMatriz(size);
        int[] combitriz =Combitriz(matriz);
        System.out.println("Matriz Generada");
        PrintMatriz(matriz);
        System.out.println("");
        System.out.println("Resultados Combitriz: ");
        PrintArray(combitriz);
        
    }
    
     public static int leerEnteros(String mensaje,Scanner leer, int minimo, int maximo)
    {
        
        while(true)
        {
            if(!leer.hasNextInt()) 
            {
                System.out.println(mensaje);
                leer.nextLine();
                continue;
            }
            int numero = leer.nextInt();
            leer.nextLine();
            
            if(numero >= minimo && numero <= maximo)
                return numero;
         
            else
            {
                System.out.printf("El valor debe estar entre %d y %d%n",minimo,maximo);
            }
        }
    }
     
     public static int [][] GenerarMatriz(int size)
     {
     int [][] matriz = new int [size][size];
     
     
         for (int i = 0; i < matriz.length; i++) 
         {
             for (int j = 0; j < matriz[0].length; j++) 
             {
                 matriz[i][j] = rnd.nextInt(1 ,10);
             }
         }
         return matriz;
     }
     
     public static int [] Combitriz(int [][] matriz)
     {
         int [] combitiriz = new int[4];
         
         //Diagonal Suma
         int diagonal_suma = 0;
         
         for (int i = 0; i < matriz.length; i++) 
         {
             diagonal_suma += matriz[i][i];
         }
         
         //Diagonal Inversa Multiplicacion
         
         int posicion_diagonal = matriz.length-1;
         
         int diagonal_inversa_multiplicacion = 1;
         
         for (int i = 0; i < matriz.length; i++) 
         {
             
             diagonal_inversa_multiplicacion *= matriz[i][posicion_diagonal];
             posicion_diagonal --;
         }
         
         // Exterior Suma
         
         int suma_exterior =0;
         for (int i = 0; i < matriz.length; i++)
         {
             for (int j = 0; j < matriz[0].length; j++) 
                 {
                     if (j==0|| j == matriz[0].length - 1)
                     {
                         suma_exterior += matriz[i][j];
                     }
                      else if (i == 0 || i == matriz.length -1)
                      {
                       suma_exterior += matriz[j][i];
                      }
                 }
         }
         
         
         // Interior Suma
         
         int suma_total_de_matriz= 0;
         for (int i = 0; i < matriz.length; i++) 
         {
             for (int j = 0; j < matriz[0].length; j++) 
             {
                 suma_total_de_matriz += matriz[i][j];
             }
         }
         
         int suma_interior = suma_total_de_matriz - suma_exterior;
         
         combitiriz[0] = diagonal_suma;
         combitiriz[1] = diagonal_inversa_multiplicacion;
         combitiriz[2] = suma_exterior;
         combitiriz[3] = suma_interior;
         return combitiriz;
     }
     
     
     public static void PrintMatriz(int [] [] matriz)
     {
         for (int i = 0; i < matriz.length; i++) 
         {
             for (int j = 0; j < matriz[0].length;j++) 
             {
                 System.out.printf("[ %d ] ",matriz[i][j]);
             }
             System.out.println();
         }
     }
     
     public static void PrintArray(int [] arreglo)
    {
        for (int i = 0; i < arreglo.length; i++)
        {
            System.out.printf("[ %d ]",arreglo[i]);
        }
    }
}