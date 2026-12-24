
import java.util.ArrayList;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author javie
 */
public class RegistroConsola {
    
    private ArrayList<Consola> listaConsolas;

    public RegistroConsola() {
        listaConsolas = new ArrayList<>();
    }
    
    public void listarConsolas(){
        for (Consola i : listaConsolas) {
            System.out.println(i);
        }
    }
    
    public boolean buscarConsola(String id){
        for (Consola i : listaConsolas) {
            if (i.getId().equalsIgnoreCase(id)){
                return true;
            }
        }
        return false;
    }
    
    public void agregarConsola(Consola consola){
        if (buscarConsola(consola.getId())) {
            System.out.println("CONSOLA YA REGISTRADA");
        } else {
            listaConsolas.add(consola);
            System.out.println("LA CONSOLA FUE AGREGADA CON EXITO");
        }
    }
    
    public void eliminarConsola(Consola consola){
        if (buscarConsola(consola.getId())) {
            listaConsolas.remove(consola);
            System.out.println("CONSOLA ELIMINADA CON EXITO");
        } else {
            System.out.println("LA CONSOLA NO SE PUDO ELIMINAR");
        }
    }
    
    public int obtenerConsolasCaras(){
        int cantidad=0;
        for (Consola i : listaConsolas) {
            if (i.getPrecio()>500_000) {
                cantidad++;
            }
        }
        return cantidad;
    }
    
    public void ClasificacionDeConsolas(){
        int cantidadSobremesa=0, cantidadPortatil=0;
        
        for (Consola i : listaConsolas) {
            if (i.getClass().getName().equalsIgnoreCase("CONSOLAPORTATIL")) {
                cantidadPortatil++;
            } 
            else {
                cantidadSobremesa++;
            }
        }
        System.out.println("CANTIDAD DE CONSOLA PORTATIL VENDIDAS "+cantidadPortatil);
        System.out.println("CANTIDAD DE CONSOLA SOBREMESA VENDIDAS "+cantidadSobremesa);
    }
    
}
