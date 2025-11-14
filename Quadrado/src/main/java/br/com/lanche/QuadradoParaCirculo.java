package br.com.lanche;

public class QuadradoParaCirculo implements FormaGeometrica {
    private final Quadrado quadrado;

   public QuadradoParaCirculo(Quadrado quadrado){
    this.quadrado = quadrado;
   }
   public double calcularArea(){
       return Math.PI * this.quadrado.getLado() * this.quadrado.getLado();
   }
}