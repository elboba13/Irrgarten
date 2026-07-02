/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package irrgarten;

/**
 *
 * @author dario
 */
public class WeaponCardDeck extends CardDeck<Weapon> {
    @Override
    protected void addCards(){
        for(int i=0; i< MAX_CARDS; i++){
            float power=Dice.weaponPower();
            int uses=Dice.usesLeft();
            Weapon w = new Weapon(power,uses);
            addCard(w);
                 
        }
    }
}
