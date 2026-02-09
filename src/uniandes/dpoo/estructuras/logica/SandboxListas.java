package uniandes.dpoo.estructuras.logica;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;


public class SandboxListas
{
    private List<Integer> listaEnteros;
    private List<String> listaCadenas;

    public SandboxListas( )
    {
        listaEnteros = new ArrayList<Integer>( );
        listaCadenas = new ArrayList<String>( );
    }

    public int getCantidadEnteros( )
    {
        return listaEnteros.size( );
    }

    public int getCantidadCadenas( )
    {
        return listaCadenas.size( );
    }

    public List<Integer> getCopiaEnteros( )
    {
        return new ArrayList<Integer>( listaEnteros );
    }

    public List<String> getCopiaCadenas( )
    {
        return new ArrayList<String>( listaCadenas );
    }

    public int[] getEnterosComoArreglo( )
    {
        int[] copia = new int[ listaEnteros.size( ) ];
        for( int i = 0; i < listaEnteros.size( ); i++ )
        {
            copia[ i ] = listaEnteros.get( i );
        }
        return copia;
    }

    public void agregarEntero( int entero )
    {
        listaEnteros.add( entero );
    }

    public void agregarCadena( String cadena )
    {
        listaCadenas.add( cadena );
    }

    public void eliminarEntero( int valor )
    {

        for( int i = 0; i < listaEnteros.size( ); i++ )
        {
            if( listaEnteros.get( i ) == valor )
            {
                listaEnteros.remove( i );
                i--; 
            }
        }
    }

    public void eliminarCadena( String cadena )
    {

        for( int i = 0; i < listaCadenas.size( ); i++ )
        {
            if( listaCadenas.get( i ).equals( cadena ) )
            {
                listaCadenas.remove( i );
                i--;
            }
        }
    }

    public void eliminarEnteroPorPosicion( int posicion )
    {
        if( posicion < 0 || posicion >= listaEnteros.size( ) )
            return;

        listaEnteros.remove( posicion );
    }

    public void insertarEntero( int entero, int posicion )
    {
        int pos;
        if( posicion < 0 )
            pos = 0;
        else if( posicion > listaEnteros.size( ) )
            pos = listaEnteros.size( );
        else
            pos = posicion;

        listaEnteros.add( pos, entero );
    }

    public void reiniciarArregloEnteros( double[] valores )
    {
        listaEnteros.clear( );
        for( int i = 0; i < valores.length; i++ )
        {
            listaEnteros.add( (int) valores[ i ] );
        }
    }

    public void reiniciarArregloCadenas( List<Object> objetos )
    {
        listaCadenas.clear( );
        for( int i = 0; i < objetos.size( ); i++ )
        {
            listaCadenas.add( String.valueOf( objetos.get( i ) ) );
        }
    }

    public void volverPositivos( )
    {
        for( int i = 0; i < listaEnteros.size( ); i++ )
        {
            int v = listaEnteros.get( i );
            if( v < 0 )
                listaEnteros.set( i, v * -1 );
        }
    }


    public void organizarEnteros( )
    {

        for( int i = 0; i < listaEnteros.size( ); i++ )
        {
            int posMax = i;
            for( int j = i + 1; j < listaEnteros.size( ); j++ )
            {
                if( listaEnteros.get( j ) > listaEnteros.get( posMax ) )
                    posMax = j;
            }

            int tmp = listaEnteros.get( i );
            listaEnteros.set( i, listaEnteros.get( posMax ) );
            listaEnteros.set( posMax, tmp );
        }
    }

    public void organizarCadenas( )
    {

        for( int i = 0; i < listaCadenas.size( ); i++ )
        {
            int posMin = i;
            for( int j = i + 1; j < listaCadenas.size( ); j++ )
            {
                if( listaCadenas.get( j ).compareTo( listaCadenas.get( posMin ) ) < 0 )
                    posMin = j;
            }

            String tmp = listaCadenas.get( i );
            listaCadenas.set( i, listaCadenas.get( posMin ) );
            listaCadenas.set( posMin, tmp );
        }
    }

    public int contarApariciones( int valor )
    {
        int contador = 0;
        for( int i = 0; i < listaEnteros.size( ); i++ )
        {
            if( listaEnteros.get( i ) == valor )
                contador++;
        }
        return contador;
    }

    public int contarApariciones( String cadena )
    {
        int contador = 0;
        for( int i = 0; i < listaCadenas.size( ); i++ )
        {
            if( listaCadenas.get( i ).equalsIgnoreCase( cadena ) )
                contador++;
        }
        return contador;
    }

    public int contarEnterosRepetidos( )
    {
        HashMap<Integer, Integer> conteos = new HashMap<Integer, Integer>( );

        for( int i = 0; i < listaEnteros.size( ); i++ )
        {
            int v = listaEnteros.get( i );
            Integer c = conteos.get( v );
            if( c == null )
                conteos.put( v, 1 );
            else
                conteos.put( v, c + 1 );
        }

        int repetidos = 0;
        for( Integer llave : conteos.keySet( ) )
        {
            if( conteos.get( llave ) > 1 )
                repetidos++;
        }
        return repetidos;
    }

    public boolean compararArregloEnteros( int[] otroArreglo )
    {
        if( otroArreglo == null )
            return false;

        if( listaEnteros.size( ) != otroArreglo.length )
            return false;

        for( int i = 0; i < otroArreglo.length; i++ )
        {
            if( listaEnteros.get( i ) != otroArreglo[ i ] )
                return false;
        }
        return true;
    }

    public void generarEnteros( int cantidad, int minimo, int maximo )
    {
        if( cantidad < 0 )
            cantidad = 0;

        listaEnteros.clear( );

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
        for( int i = 0; i < cantidad; i++ )
        {
            listaEnteros.add( actual );
            actual++;

            if( actual > max )
                actual = min;
        }


        for( int i = listaEnteros.size( ) - 1; i > 0; i-- )
        {
            int j = (int)( Math.random( ) * ( i + 1 ) );

            int tmp = listaEnteros.get( i );
            listaEnteros.set( i, listaEnteros.get( j ) );
            listaEnteros.set( j, tmp );
        }
    }

}
