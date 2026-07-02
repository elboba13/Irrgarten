/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package irrgarten;

/**
 *
 * @author dario
 */
public class Armor {
    private static final int NUM_PIECES=2;
    float protectionShield;
    int usesShield;
    float protectionArmor;
    Shield s;

    Armor(float protectionArmor){
        this(protectionArmor,15.0f,5);
    }
    
    Armor(float protectionArmor, float protectionShield, int usesShield){
        this.protectionArmor=protectionArmor;
        this.protectionShield=protectionShield;
        this.usesShield=usesShield;
        //Creamos escudo
        s= new Shield(protectionShield, usesShield);
    }
    
}
