/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package irrgarten;

/**
 *
 * @author dario
 */
public class Shield extends CombatElement {
   
    //Constructor clase Shield
    Shield(float protection, int uses){
        super(protection, uses);
    }
    
    //Método de instancia público protect
    public float protect(){
        return super.produceEffect();
    }
    
    //Método de instancia público toString
    @Override
    public String toString(){
        return "S" + super.toString();
    }

}
