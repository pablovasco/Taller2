package uniandes.dpoo.estructuras.logica; 

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SandboxMapas
{
    private Map<String, String> mapaCadenas;

    public SandboxMapas( )
    {
        mapaCadenas = new HashMap<String, String>( );
    }

    public List<String> getValoresComoLista( )
    {
        ArrayList<String> valores = new ArrayList<String>( mapaCadenas.values( ) );


        for( int i = 0; i < valores.size( ); i++ )
        {
            int posMin = i;
            for( int j = i + 1; j < valores.size( ); j++ )
            {
                if( valores.get( j ).compareTo( valores.get( posMin ) ) < 0 )
                    posMin = j;
            }
            String tmp = valores.get( i );
            valores.set( i, valores.get( posMin ) );
            valores.set( posMin, tmp );
        }

        return valores;
    }

    public List<String> getLlavesComoListaInvertida( )
    {
        ArrayList<String> llaves = new ArrayList<String>( mapaCadenas.keySet( ) );


        for( int i = 0; i < llaves.size( ); i++ )
        {
            int posMax = i;
            for( int j = i + 1; j < llaves.size( ); j++ )
            {
                if( llaves.get( j ).compareTo( llaves.get( posMax ) ) > 0 )
                    posMax = j;
            }
            String tmp = llaves.get( i );
            llaves.set( i, llaves.get( posMax ) );
            llaves.set( posMax, tmp );
        }

        return llaves;
    }

    public String getPrimera( )
    {
        if( mapaCadenas.isEmpty( ) )
            return null;

        String menor = null;
        for( String llave : mapaCadenas.keySet( ) )
        {
            if( menor == null || llave.compareTo( menor ) < 0 )
                menor = llave;
        }
        return menor;
    }

    public String getUltima( )
    {
        if( mapaCadenas.isEmpty( ) )
            return null;

        String mayor = null;
        for( String valor : mapaCadenas.values( ) )
        {
            if( mayor == null || valor.compareTo( mayor ) > 0 )
                mayor = valor;
        }
        return mayor;
    }

    public Collection<String> getLlaves( )
    {
        ArrayList<String> llavesMayus = new ArrayList<String>( );
        for( String llave : mapaCadenas.keySet( ) )
        {
            llavesMayus.add( llave.toUpperCase( ) );
        }
        return llavesMayus;
    }

    public int getCantidadCadenasDiferentes( )
    {
        ArrayList<String> unicos = new ArrayList<String>( );

        for( String valor : mapaCadenas.values( ) )
        {
            boolean yaEstaba = false;
            for( int i = 0; i < unicos.size( ); i++ )
            {
                if( unicos.get( i ).equals( valor ) )
                {
                    yaEstaba = true;
                    break;
                }
            }
            if( !yaEstaba )
                unicos.add( valor );
        }

        return unicos.size( );
    }

    public void agregarCadena( String cadena )
    {

        String llave = new StringBuilder( cadena ).reverse( ).toString( );
        mapaCadenas.put( llave, cadena );
    }

    public void eliminarCadenaConLLave( String llave )
    {
        mapaCadenas.remove( llave );
    }

    public void eliminarCadenaConValor( String valor )
    {
        ArrayList<String> llavesAEliminar = new ArrayList<String>( );

        for( String llave : mapaCadenas.keySet( ) )
        {
            if( mapaCadenas.get( llave ).equals( valor ) )
            {
                llavesAEliminar.add( llave );
            }
        }

        for( int i = 0; i < llavesAEliminar.size( ); i++ )
        {
            mapaCadenas.remove( llavesAEliminar.get( i ) );
        }
    }

    public void reiniciarMapaCadenas( List<Object> objetos )
    {
        mapaCadenas.clear( );

        for( int i = 0; i < objetos.size( ); i++ )
        {
            String valor = String.valueOf( objetos.get( i ) );
            String llave = new StringBuilder( valor ).reverse( ).toString( );
            mapaCadenas.put( llave, valor );
        }
    }

    public void volverMayusculas( )
    {
        Map<String, String> nuevo = new HashMap<String, String>( );

        for( String llave : mapaCadenas.keySet( ) )
        {
            String valor = mapaCadenas.get( llave );
            nuevo.put( llave.toUpperCase( ), valor );
        }

        mapaCadenas = nuevo;
    }

    public boolean compararValores( String[] otroArreglo )
    {
        if( otroArreglo == null )
            return false;

        for( int i = 0; i < otroArreglo.length; i++ )
        {
            boolean esta = false;
            for( String valor : mapaCadenas.values( ) )
            {
                if( valor.equals( otroArreglo[ i ] ) )
                {
                    esta = true;
                    break;
                }
            }
            if( !esta )
                return false;
        }

        return true;
    }
}
