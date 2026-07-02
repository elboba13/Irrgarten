/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package irrgarten;

public class ShieldCardDeck extends  CardDeck<Shield> {
    
    @Override
    protected void addCards(){
        for(int i=0; i< MAX_CARDS; i++){
            float power=Dice.shieldPower();
            int uses=Dice.usesLeft();
            Shield s= new Shield(power,uses);
            addCard(s);
                 
        }
    }
}
