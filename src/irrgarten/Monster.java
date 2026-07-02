package irrgarten;

public class Monster extends LabyrinthCharacter {

    private static final int INITIAL_HEALTH = 5;
    private static final int NO_POSITION = -1;

    // Constructor
    Monster(String name, float intelligence, float strength){
        super(name, intelligence, strength, INITIAL_HEALTH);
        setPos(NO_POSITION, NO_POSITION);
    }

    @Override
    public String toString(){
        return "M[" + super.toString() + "]";
    }
    
    @Override
    public boolean defend(float attack){
         boolean isDead=dead();
        if(!isDead){ //Si no estamos muertos
            float defensiveEnergy=Dice.intensity(getIntelligence()); //Intentamos defendernos
            if(defensiveEnergy < attack){
                gotWounded(); //Herimos monstruo
                isDead=dead();
            }        
        }
        return isDead;
    }
    
    @Override
     public float attack(){ //hacer abstracto
        return Dice.intensity(getHealth());
    }

}
