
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
public class Estacion
{
    static Scanner leer = new Scanner(System.in);
    static Random rnd = new Random();
    public static void Ejecutar()
    {
        System.out.println("Ingrese la temperatura minima (0 a 45)");
       int temperatura_minima = leerEnteros("Error Ingrese una temperatura valida",leer,0,45);
        System.out.println("Ingrese la temperatura maxima(0 a 45)");
        int temperatura_maxima = leerEnteros("Error Ingrese una temperatura valida",leer,0,45);
        
        while(temperatura_maxima < temperatura_minima)
        {
            System.out.println("Error temperatura minima no puede ser mayor a la maxima");
            System.out.println("Ingrese la temperatura minima (0 a 45)");
            temperatura_minima = leerEnteros("Error Ingrese una temperatura valida",leer,0,45);
            System.out.println("Ingrese la temperatura maxima(0 a 45)");
            temperatura_maxima = leerEnteros("Error Ingrese una temperatura valida",leer,0,45);
        }
        System.out.println("Temperaturas Registradas hora (0 a 23): ");
        int [] temperaturas = GenerarTemperaturas(temperatura_minima,temperatura_maxima);
        int picos = ContarPicos(temperaturas);
        int [] diferencia = Diferencias (temperaturas);
        
        PrintArray(temperaturas);
        System.out.println("");
        System.out.println("La cantidad de picos es de: " + picos);
        System.out.println("Diferencia entre horas: ");
        PrintArray(diferencia);
        System.out.println("");
        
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
    
    public static int [] GenerarTemperaturas(int temperatura_minima, int temperatura_maxima)
    {
        if (temperatura_minima > temperatura_maxima) 
        {   
        }
        int [] arreglo  = new int[24];
        for (int i = 0; i < arreglo.length; i++) 
        {
            arreglo[i] = rnd.nextInt(temperatura_minima, temperatura_maxima+1);
        }
        return arreglo;
    }
    
    
    public static int ContarPicos(int [] temperaturas)
    {
        int contador_picos = 0;
        if (temperaturas != null)
        {
            for (int i = 1; i < temperaturas.length - 2; i++)
            {
                if (temperaturas[i] > temperaturas[i-1]&& temperaturas[i] > temperaturas [i+1])
                {
                contador_picos ++;    
                }
            }
            return contador_picos;
        }
        return  -1;
    }
    
    public static int [] Diferencias(int [] temperaturas)
    {
        if (temperaturas != null) 
        {
            int [] diferencia = new int[23];
            for (int i = 0; i < diferencia.length; i++) 
            {
            diferencia [i] = temperaturas [i+1] - temperaturas[i];    
            }
            return diferencia;
        }
        return temperaturas;
    } 
    public static void PrintArray(int [] arreglo)
    {
        for (int i = 0; i < arreglo.length; i++)
        {
            System.out.printf("[ %d ]",arreglo[i]);
        }
    
    }
}


