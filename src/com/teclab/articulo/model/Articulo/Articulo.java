package com.teclab.articulo.model.Articulo;

import com.teclab.articulo.model.Categoria;

public class Articulo {
    private int codigo;
    private String nombre;
    private Double precio;
    private Categoria categoria;

    public Articulo(int codigo,String nombre,Double precio,Categoria categoria){

        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.categoria = categoria;
    }

    public int getCodigo(){
        return codigo;
    }
    public void setcodigo(int codigo){
        this.codigo = codigo;
    }
    public String getNombre(){
        return nombre;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public double getPrecio(){
        return precio;
    }
    public void setPrecio(double precio){
        this.precio = precio;
    }
    public Categoria getCategoria(){
        return categoria;
    }
    public void setCategoria(Categoria categoria){
        this.categoria = categoria;
    }

    @Override
    public String toString() {
        return "Artículo {" +
                "código=" + codigo +
                ", nombre='" + nombre + '\'' +
                ", precio=" + precio +
                ", categoría='" + categoria.getNombre() + '\'' +
                '}';
    };

}
