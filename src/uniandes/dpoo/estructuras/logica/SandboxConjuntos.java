package uniandes.dpoo.estructuras.logica;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.NavigableSet;
import java.util.TreeSet;
import java.util.Collections;
import java.util.Iterator;


public class SandboxConjuntos
{

    private NavigableSet<String> arbolCadenas;


    public SandboxConjuntos( )
    {
        arbolCadenas = new TreeSet<String>( );
    }


    public List<String> getCadenasComoLista( )
    {
        return new ArrayList<String>( arbolCadenas );
    }


    public List<String> getCadenasComoListaInvertida( )
    {
        ArrayList<String> lista = new ArrayList<String>( );
        Iterator<String> it = arbolCadenas.descendingIterator( );
        while( it.hasNext( ) )
        {
            lista.add( it.next( ) );
        }
        return lista;
    }


    public String getPrimera( )
    {
        if( arbolCadenas.isEmpty( ) )
            return null;
        return arbolCadenas.first( );
    }


    public String getUltima( )
    {
        if( arbolCadenas.isEmpty( ) )
            return null;
        return arbolCadenas.last( );
    }


    public Collection<String> getSiguientes( String cadena )
    {

        return arbolCadenas.tailSet( cadena, true );
    }


    public int getCantidadCadenas( )
    {
        return arbolCadenas.size( );
    }


    public void agregarCadena( String cadena )
    {
        arbolCadenas.add( cadena );
    }


    public void eliminarCadena( String cadena )
    {
        arbolCadenas.remove( cadena );
    }


    public void eliminarCadenaSinMayusculasOMinusculas( String cadena )
    {

        ArrayList<String> porEliminar = new ArrayList<String>( );

        for( String s : arbolCadenas )
        {
            if( s.equalsIgnoreCase( cadena ) )
            {
                porEliminar.add( s );
            }
        }

        for( int i = 0; i < porEliminar.size( ); i++ )
        {
            arbolCadenas.remove( porEliminar.get( i ) );
        }
    }


    public void eliminarPrimera( )
    {

        arbolCadenas.pollFirst( );
    }


    public void reiniciarConjuntoCadenas( List<Object> objetos )
    {
        arbolCadenas.clear( );
        for( int i = 0; i < objetos.size( ); i++ )
        {
            arbolCadenas.add( String.valueOf( objetos.get( i ) ) );
        }
    }


    public void volverMayusculas( )
    {
        NavigableSet<String> nuevo = new TreeSet<String>( );
        for( String s : arbolCadenas )
        {
            nuevo.add( s.toUpperCase( ) );
        }
        arbolCadenas = nuevo;
    }


    public TreeSet<String> invertirCadenas( )
    {
        TreeSet<String> invertido = new TreeSet<String>( Collections.reverseOrder( ) );
        invertido.addAll( arbolCadenas );
        return invertido;
    }


    public boolean compararElementos( String[] otroArreglo )
    {
        if( otroArreglo == null )
            return false;

        for( int i = 0; i < otroArreglo.length; i++ )
        {
            if( !arbolCadenas.contains( otroArreglo[i] ) )
                return false;
        }
        return true;
    }
}
