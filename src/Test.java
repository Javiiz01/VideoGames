/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author javie
 */
public class Test {
    
    public static void main(String[] args) {
        
        ConsolaPortatil consolaPortatil1 = new ConsolaPortatil(10, "123", "NINTENDO", "GAME BOY", 100_000);
        ConsolaSobremesa consolaSobremesa1 = new ConsolaSobremesa(4, "456", "XBOX", "ONE", 600_000);
        ConsolaSobremesa consolaSobremesa2 = new ConsolaSobremesa(2, "4567", "XBOX", "360", 300_000);
        RegistroConsola registroconsola1 = new RegistroConsola();
        registroconsola1.agregarConsola(consolaPortatil1);
        registroconsola1.agregarConsola(consolaSobremesa1);
        registroconsola1.agregarConsola(consolaSobremesa2);
        registroconsola1.listarConsolas();
        registroconsola1.ClasificacionDeConsolas();
        registroconsola1.eliminarConsola(consolaSobremesa2);
        registroconsola1.listarConsolas();
        System.out.println("CANTIDAD DE CONSOLAS "+registroconsola1.obtenerConsolasCaras());
    }
    
}
