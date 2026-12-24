/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author javie
 */
public class ConsolaSobremesa extends Consola implements ICalculable{
    
    private int numeroDeControles;
    private double descuentoSobremesa = 10;

    public ConsolaSobremesa() {
    }

    public ConsolaSobremesa(int numeroDeControles, String id, String marca, String modelo, double precio) {
        super(id, marca, modelo, precio);
        this.numeroDeControles = numeroDeControles;
    }

    public int getNumeroDeControles() {
        return numeroDeControles;
    }

    public void setNumeroDeControles(int numeroDeControles) {
        this.numeroDeControles = numeroDeControles;
    }

    public double getDescuentoSobremesa() {
        return descuentoSobremesa;
    }

    public void setDescuentoSobremesa(double descuentoSobremesa) {
        this.descuentoSobremesa = descuentoSobremesa;
    }

    @Override
    public String toString() {
        return super.toString()+"ConsolaSobremesa{" + "numeroDeControles=" + numeroDeControles + ", descuentoSobremesa=" + descuentoSobremesa + '}';
    }
    
    @Override
    public String clasificacion() {
        return "Sobremesa";
    }

    @Override
    public void calcularPrecioFinal() {
        double precioBruto, precioFinal;
        precioBruto=(precio-((descuentoSobremesa*precio)/100));
        precioFinal=precioBruto+(precioBruto*IVA);
        System.out.println("EL PRECIO FINAL ES DE $"+precioFinal);
    }
    
}
