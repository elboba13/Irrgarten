/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package irrgarten;

/**
 *
 * @author dario
 */
public class Weapon extends CombatElement {
    
    //Constructor de la clase Weapon
    Weapon(float power, int uses){
        super(power, uses);
    }
    
    //Método de instancia público de ataque
    public float attack(){
        return super.produceEffect();
    }
    
    //Método de instancia público toString
    @Override
    public String toString(){
        return "W" + super.toString();
    }
    
}
