package br.com.lanche;

public class Main {
        public static void main(String[] args) {
                Quadrado quadrado = new Quadrado(5);
                FormaGeometrica formaAdaptada = new QuadradoParaCirculo(quadrado);
                double area = formaAdaptada.calcularArea();

                System.out.println("Lado do quadrado: " + quadrado.getLado());
                System.out.println("Área considerando o quadrado como círculo: " + area);
                System.out.println("Area do quadrado: " + area);
            }
        }