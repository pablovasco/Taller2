package uniandes.dpoo.estructuras.logica;

import java.util.HashMap;


public class SandboxArreglos
{

    private int[] arregloEnteros;


    private String[] arregloCadenas;


    public SandboxArreglos( )
    {
        arregloEnteros = new int[]{};
        arregloCadenas = new String[]{};
    }

    public int[] getArregloEnteros() {
        return arregloEnteros;
    }

    public void setArregloEnteros(int[] arregloEnteros) {
        this.arregloEnteros = arregloEnteros;
    }

    public String[] getArregloCadenas() {
        return arregloCadenas;
    }

    public void setArregloCadenas(String[] arregloCadenas) {
        this.arregloCadenas = arregloCadenas;
    }


    public int[] getCopiaEnteros( )
    {
        int[] copia = new int[arregloEnteros.length];
        for( int i = 0; i < arregloEnteros.length; i++ )
        {
            copia[i] = arregloEnteros[i];
        }
        return copia;
    }


    public String[] getCopiaCadenas( )
    {
        String[] copia = new String[arregloCadenas.length];
        for( int i = 0; i < arregloCadenas.length; i++ )
        {
            copia[i] = arregloCadenas[i];
        }
        return copia;
    }


    public int getCantidadEnteros( )
    {
        return arregloEnteros.length;
    }


    public int getCantidadCadenas( )
    {
        return arregloCadenas.length;
    }


    public void agregarEntero( int entero )
    {
        int[] nuevo = new int[arregloEnteros.length + 1];
        for( int i = 0; i < arregloEnteros.length; i++ )
        {
            nuevo[i] = arregloEnteros[i];
        }
        nuevo[nuevo.length - 1] = entero;
        arregloEnteros = nuevo;
    }


    public void agregarCadena( String cadena )
    {
        String[] nuevo = new String[arregloCadenas.length + 1];
        for( int i = 0; i < arregloCadenas.length; i++ )
        {
            nuevo[i] = arregloCadenas[i];
        }
        nuevo[nuevo.length - 1] = cadena;
        arregloCadenas = nuevo;
    }


    public void eliminarEntero( int valor )
    {
        int cantidadQueQuedan = 0;
        for( int i = 0; i < arregloEnteros.length; i++ )
        {
            if( arregloEnteros[i] != valor )
                cantidadQueQuedan++;
        }

        int[] nuevo = new int[cantidadQueQuedan];
        int j = 0;
        for( int i = 0; i < arregloEnteros.length; i++ )
        {
            if( arregloEnteros[i] != valor )
            {
                nuevo[j] = arregloEnteros[i];
                j++;
            }
        }
        arregloEnteros = nuevo;
    }


    public void eliminarCadena( String cadena )
    {
        int cantidadQueQuedan = 0;
        for( int i = 0; i < arregloCadenas.length; i++ )
        {
            if( !arregloCadenas[i].equals( cadena ) )
                cantidadQueQuedan++;
        }

        String[] nuevo = new String[cantidadQueQuedan];
        int j = 0;
        for( int i = 0; i < arregloCadenas.length; i++ )
        {
            if( !arregloCadenas[i].equals( cadena ) )
            {
                nuevo[j] = arregloCadenas[i];
                j++;
            }
        }
        arregloCadenas = nuevo;
    }


    public void insertarEntero( int entero, int posicion )
    {
        int pos;
        if( posicion < 0 )
            pos = 0;
        else if( posicion > arregloEnteros.length )
            pos = arregloEnteros.length;
        else
            pos = posicion;

        int[] nuevo = new int[arregloEnteros.length + 1];


        for( int i = 0; i < pos; i++ )
        {
            nuevo[i] = arregloEnteros[i];
        }


        nuevo[pos] = entero;


        for( int i = pos; i < arregloEnteros.length; i++ )
        {
            nuevo[i + 1] = arregloEnteros[i];
        }

        arregloEnteros = nuevo;
    }


    public void eliminarEnteroPorPosicion( int posicion )
    {
        if( posicion < 0 || posicion >= arregloEnteros.length )
            return;

        int[] nuevo = new int[arregloEnteros.length - 1];

        int j = 0;
        for( int i = 0; i < arregloEnteros.length; i++ )
        {
            if( i != posicion )
            {
                nuevo[j] = arregloEnteros[i];
                j++;
            }
        }

        arregloEnteros = nuevo;
    }


    public void reiniciarArregloEnteros( double[] valores )
    {
        int[] nuevo = new int[valores.length];
        for( int i = 0; i < valores.length; i++ )
        {
            nuevo[i] = (int) valores[i];
        }
        arregloEnteros = nuevo;
    }


    public void reiniciarArregloCadenas( Object[] objetos )
    {
        String[] nuevo = new String[objetos.length];
        for( int i = 0; i < objetos.length; i++ )
        {

            nuevo[i] = String.valueOf( objetos[i] );
        }
        arregloCadenas = nuevo;
    }


    public void volverPositivos( )
    {
        for( int i = 0; i < arregloEnteros.length; i++ )
        {
            if( arregloEnteros[i] < 0 )
                arregloEnteros[i] = arregloEnteros[i] * -1;
        }
    }


    public void organizarEnteros( )
    {

        for( int i = 0; i < arregloEnteros.length; i++ )
        {
            int posMin = i;
            for( int j = i + 1; j < arregloEnteros.length; j++ )
            {
                if( arregloEnteros[j] < arregloEnteros[posMin] )
                    posMin = j;
            }
            int tmp = arregloEnteros[i];
            arregloEnteros[i] = arregloEnteros[posMin];
            arregloEnteros[posMin] = tmp;
        }
    }


    public void organizarCadenas( )
    {

        for( int i = 0; i < arregloCadenas.length; i++ )
        {
            int posMin = i;
            for( int j = i + 1; j < arregloCadenas.length; j++ )
            {
                if( arregloCadenas[j].compareTo( arregloCadenas[posMin] ) < 0 )
                    posMin = j;
            }
            String tmp = arregloCadenas[i];
            arregloCadenas[i] = arregloCadenas[posMin];
            arregloCadenas[posMin] = tmp;
        }
    }


    public int contarApariciones( int valor )
    {
        int contador = 0;
        for( int i = 0; i < arregloEnteros.length; i++ )
        {
            if( arregloEnteros[i] == valor )
                contador++;
        }
        return contador;
    }


    public int contarApariciones( String cadena )
    {
        int contador = 0;
        for( int i = 0; i < arregloCadenas.length; i++ )
        {
            if( arregloCadenas[i].equalsIgnoreCase( cadena ) )
                contador++;
        }
        return contador;
    }


    public int[] buscarEntero( int valor )
    {
        int apariciones = contarApariciones( valor );
        int[] posiciones = new int[apariciones];

        int j = 0;
        for( int i = 0; i < arregloEnteros.length; i++ )
        {
            if( arregloEnteros[i] == valor )
            {
                posiciones[j] = i;
                j++;
            }
        }
        return posiciones;
    }


    public int[] calcularRangoEnteros( )
    {
        if( arregloEnteros.length == 0 )
            return new int[]{};

        int min = arregloEnteros[0];
        int max = arregloEnteros[0];

        for( int i = 1; i < arregloEnteros.length; i++ )
        {
            if( arregloEnteros[i] < min )
                min = arregloEnteros[i];
            if( arregloEnteros[i] > max )
                max = arregloEnteros[i];
        }

        return new int[]{ min, max };
    }


    public HashMap<Integer, Integer> calcularHistograma( )
    {
        HashMap<Integer, Integer> histograma = new HashMap<Integer, Integer>();

        for( int i = 0; i < arregloEnteros.length; i++ )
        {
            int v = arregloEnteros[i];
            Integer conteo = histograma.get( v );
            if( conteo == null )
                histograma.put( v, 1 );
            else
                histograma.put( v, conteo + 1 );
        }

        return histograma;
    }


    public int contarEnterosRepetidos( )
    {
        HashMap<Integer, Integer> histograma = calcularHistograma( );
        int repetidos = 0;

        for( Integer llave : histograma.keySet( ) )
        {
            if( histograma.get( llave ) > 1 )
                repetidos++;
        }

        return repetidos;
    }


    public boolean compararArregloEnteros( int[] otroArreglo )
    {
        if( otroArreglo == null )
            return false;

        if( arregloEnteros.length != otroArreglo.length )
            return false;

        for( int i = 0; i < arregloEnteros.length; i++ )
        {
            if( arregloEnteros[i] != otroArreglo[i] )
                return false;
        }

        return true;
    }


    public boolean mismosEnteros( int[] otroArreglo )
    {
        if( otroArreglo == null )
            return false;

        if( arregloEnteros.length != otroArreglo.length )
            return false;


        int[] a = getCopiaEnteros( );
        int[] b = new int[otroArreglo.length];
        for( int i = 0; i < otroArreglo.length; i++ )
        {
            b[i] = otroArreglo[i];
        }


        for( int i = 0; i < a.length; i++ )
        {
            int posMin = i;
            for( int j = i + 1; j < a.length; j++ )
            {
                if( a[j] < a[posMin] )
                    posMin = j;
            }
            int tmp = a[i];
            a[i] = a[posMin];
            a[posMin] = tmp;
        }

        for( int i = 0; i < b.length; i++ )
        {
            int posMin = i;
            for( int j = i + 1; j < b.length; j++ )
            {
                if( b[j] < b[posMin] )
                    posMin = j;
            }
            int tmp = b[i];
            b[i] = b[posMin];
            b[posMin] = tmp;
        }


        for( int i = 0; i < a.length; i++ )
        {
            if( a[i] != b[i] )
                return false;
        }

        return true;
    }


    public void generarEnteros( int cantidad, int minimo, int maximo )
    {
        if( cantidad < 0 )
            cantidad = 0;

        arregloEnteros = new int[cantidad];

        if( cantidad == 0 )
            return;


        int min = minimo;
        int max = maximo;
        if( min > max )
        {
            int tmp = min;
            min = max;
            max = tmp;
        }


        int actual = min;
        for( int i = 0; i < arregloEnteros.length; i++ )
        {
            arregloEnteros[i] = actual;
            actual++;

            if( actual > max )
                actual = min;
        }


        for( int i = arregloEnteros.length - 1; i > 0; i-- )
        {
            int j = (int)( Math.random( ) * ( i + 1 ) );
            int tmp = arregloEnteros[i];
            arregloEnteros[i] = arregloEnteros[j];
            arregloEnteros[j] = tmp;
        }
    }



}
