package org.lessons.java.cicliabile;

public class Main {
    public static void main(String[] args) {
        
        int[] interi = new int[] {1, 2, 3, 4, 5, 6};

        IntegerArray array = new IntegerArray(interi);

        System.out.println();
        System.out.print(array.hasAncoraElementi());
        System.out.println(String.format(" - nuemero: %d",array.getElementoSuccessivo()));
        System.out.print(array.hasAncoraElementi());
        System.out.println(String.format(" - nuemero: %d",array.getElementoSuccessivo()));
        System.out.print(array.hasAncoraElementi());
        System.out.println(String.format(" - nuemero: %d",array.getElementoSuccessivo()));
        System.out.print(array.hasAncoraElementi());
        System.out.println(String.format(" - nuemero: %d",array.getElementoSuccessivo()));
        System.out.print(array.hasAncoraElementi());
        System.out.println(String.format(" - nuemero: %d",array.getElementoSuccessivo()));
        System.out.print(array.hasAncoraElementi());
        System.out.println(String.format(" - nuemero: %d",array.getElementoSuccessivo()));
        System.out.print(array.hasAncoraElementi());
        System.out.println(String.format(" - nuemero: %d",array.getElementoSuccessivo()));


        IntegerArray elencoVuoto = new IntegerArray();

        System.out.println(elencoVuoto.hasAncoraElementi());
        elencoVuoto.addElemento(5);
        elencoVuoto.addElemento(6);
        elencoVuoto.addElemento(7);
        System.out.println(elencoVuoto.hasAncoraElementi());
        System.out.println(elencoVuoto.getElementoSuccessivo());
        System.out.println(elencoVuoto.hasAncoraElementi());
        System.out.println(elencoVuoto.getElementoSuccessivo());
        System.out.println(elencoVuoto.hasAncoraElementi());
        }
    
}
