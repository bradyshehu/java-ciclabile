package org.lessons.java.cicliabile;

public class IntegerArray {

    private int[] elencoInteri;

    IntegerArray(int[] integers){
        this.elencoInteri = integers;
    }

    IntegerArray(){
        this.elencoInteri = new int[0];
    }
    
    int i = 0;
    // int j = 0;

    public int getElementoSuccessivo(){
        if( i >= elencoInteri.length){
            System.out.print("Errore, non ci sono piú elementi: ");
            return 0;
        }
        else{
            int currentElement = elencoInteri[i];
            i++;
            return currentElement;
        }
    }
    public boolean hasAncoraElementi(){
        if( i >= elencoInteri.length){
            return false;
        }
        else{
            return true;
        }
    }
    public void addElemento(int elemento){
        int[] newElenco = new int[this.elencoInteri.length + 1];

        for (int i = 0; i < this.elencoInteri.length; i++){
            newElenco[i] = this.elencoInteri[i];
        }
        newElenco[newElenco.length - 1] = elemento;
        this.elencoInteri = newElenco;
        System.out.println("Elemento aggiunto");
    }
}
