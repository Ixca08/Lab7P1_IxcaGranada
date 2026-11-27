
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
public class TreasureHunt 
{
    static Scanner leer = new Scanner(System.in);
    static Random rnd = new Random();
    
    
    public static void ejecutar()
    {
    int intentos = 10;
    int contador_tesoros = 4;
    int puntos = 0;
    char [][] mapa_oculto = GenerarMapas('X');
    char [][] mapa_visible = GenerarMapas('?');
    ColocarTesoros(mapa_oculto);
     System.out.printf("Tesoros ocultos: %d | Intentos: %d%n ",contador_tesoros,intentos);
    while(intentos > 0 || contador_tesoros > 0)
        {
           
            PrintTablero(mapa_visible);
            System.out.println("Ingrese una fila 1 a 6: ");
            int fila_usuario = leerEnteros("Error debe estar en el rango establecido", leer,1,6);
            fila_usuario = fila_usuario -1;
            System.out.println("Ingrese una columna 1 a 6: ");
            int columna_usuario = leerEnteros("Error debe estar en el rango establecido", leer,1,6);
            columna_usuario = columna_usuario -1;
            
            if(mapa_visible[fila_usuario][columna_usuario] == 'T' ||mapa_visible[fila_usuario][columna_usuario] == 'X')
            {
                System.out.println("Ya has ingresado esa coordenada");
                intentos ++;
            }
            if (mapa_oculto[fila_usuario][columna_usuario] != 'T' &&  mapa_visible[fila_usuario][columna_usuario] !='T') 
            {
                puntos += 0;
                intentos --;
                System.out.println("Fallastes...");
                 mapa_visible[fila_usuario][columna_usuario] = mapa_oculto[fila_usuario][columna_usuario];
            }
            else if ( mapa_oculto[fila_usuario][columna_usuario] == 'T')
            {
                mapa_visible[fila_usuario][columna_usuario] = mapa_oculto[fila_usuario][columna_usuario];
                System.out.println("Encontrastes un Tesoro !!");
                contador_tesoros -= 1;
                puntos += 100;
                intentos ++;
            }
             System.out.printf("Puntos: %d | Intentos: %d%n " ,puntos,intentos);
            
             if (contador_tesoros == 0) 
             {
                 System.out.println("Felicidades has Ganado");
                 break;
            }
        }
    }
    
    
    
    
    public static char[][] GenerarMapas(char simbolo)
    {
    char [][] mapa  = new char[6][6];
        for (int i = 0; i < mapa.length; i++)
        {
            for (int j = 0; j < mapa[0].length; j++)
            {
                mapa [i][j] = simbolo;
            }
        }
        return mapa;
    }
    public static char[][] ColocarTesoros(char[][] mapa)
    {
        
        for (int i = 0; i < 4; i++)
        {
            int fila = rnd.nextInt(0,6);
            int columna = rnd.nextInt(0,6);
            mapa[fila][columna] = 'T';
        }
        return mapa;
    }
    
    
    
     
     public static void PrintTablero(char[][] matriz)
     {
         for (int i = 0; i < matriz.length; i++) 
         {
             for (int j = 0; j < matriz[0].length;j++) 
             {
                 System.out.printf("[ %c ] ",matriz[i][j]);
             }
             System.out.println();
         }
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
}