/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author javie
 */
public class ConsolaPortatil extends Consola implements ICalculable{
    
    private int autonomiaBateria;
    private double descuentoPortatil=7;

    public ConsolaPortatil() {
    }

    public ConsolaPortatil(int autonomiaBateria, String id, String marca, String modelo, double precio) {
        super(id, marca, modelo, precio);
        this.autonomiaBateria = autonomiaBateria;
    }

    public int getAutonomiaBateria() {
        return autonomiaBateria;
    }

    public void setAutonomiaBateria(int autonomiaBateria) {
        this.autonomiaBateria = autonomiaBateria;
    }

    public double getDescuentoPortatil() {
        return descuentoPortatil;
    }

    public void setDescuentoPortatil(double descuentoPortatil) {
        this.descuentoPortatil = descuentoPortatil;
    }

    @Override
    public String toString() {
        return super.toString()+"ConsolaPortatil{" + "autonomiaBateria=" + autonomiaBateria + ", descuentoPortatil=" + descuentoPortatil + '}';
    }

    @Override
    public String clasificacion() {
        return "Portatil";
    }

    @Override
    public void calcularPrecioFinal() {
        double precioBruto, precioFinal;
        precioBruto=(precio-((descuentoPortatil*precio)/100));
        precioFinal=precioBruto+(precioBruto*IVA);
        System.out.println("EL PRECIO FINAL ES DE $"+precioFinal);
        
    }
    
}   