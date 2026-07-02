 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package irrgarten;
import java.util.ArrayList;
/**
 *
 * @author dario
 */
import java.util.Random;
public class Dice {
    //Atributos de clase privados
    private static final int MAX_USES = 5;                 // número máximo de usos de armas y escudos
    private static final float MAX_INTELLIGENCE = 10.0f;   // valor máximo para inteligencia
    private static final float MAX_STRENGTH = 10.0f;       // valor máximo para fuerza
    private static final double RESURRECT_PROB = 0.3;      // probabilidad de resurrección
    private static final int WEAPONS_REWARD = 2;           // máximo número de armas
    private static final int SHIELDS_REWARD = 3;           // máximo número de escudos
    private static final int HEALTH_REWARD = 5;            // máximo número de salud
    private static final int MAX_ATTACK = 3;               // potencia máxima de armas
    private static final int MAX_SHIELD = 2;               // potencia máxima de escudos
    // Generador de números aleatorios (atributo de clase)
    private static final Random generator= new Random();
    
    //Métodos de clase públicos
    //Método que devuelve nº d fil o col
    public static int randomPos(int max){ 
        if(max >0){
            return generator.nextInt(max);
        }
        else{
            return -1;
        }   
    }
    
    //Método que devuelve que jugador comineza
    public static int whoStarts(int nplayers){ 
        if(nplayers >0){
            return generator.nextInt(nplayers);
        }
        else{
            return -1;
        }
    }
    
    //Método que devuelve un valor alet. para la inteligencia
    public static float randomIntelligence(){
        return generator.nextFloat() *MAX_INTELLIGENCE;
    }
    
    //Método que devuelve un valor alet. para la fuerza
    public static float randomStrength(){
        return generator.nextFloat() *MAX_STRENGTH;
    }
    
    //Método que devuelve si un jugador puede resucitar o no
    public static boolean resurrectPlayer() {
        return generator.nextFloat() < RESURRECT_PROB;
    }
    
    //Método que devuelve cuantas armas gana el jugador
    public static int weaponsReward(){
        return generator.nextInt(WEAPONS_REWARD +1);
    }
    
    //Método que indica la cantidad de escudo que gana el jugador
    public static int shieldsReward(){
        return generator.nextInt(SHIELDS_REWARD +1);
    }
    
    //Método que indica la cantidad de salud que gana el jugador
    public static int healthReward(){
        return generator.nextInt(HEALTH_REWARD +1);
    }
    
    //Método que indica el poder de un arma
    public static float weaponPower() {
        return generator.nextFloat() * MAX_ATTACK;
    }
    
    //Método que indica el poder de un escudo
    public static float shieldPower(){
        return generator.nextFloat()*MAX_SHIELD;
    }
    
    //Método que devuelve el número de usos que se asignará a un arma o escudo
    public static int usesLeft(){
        return generator.nextInt(MAX_USES + 1);
    }
    
    //Método que devuelve la cantidad de competencia aplicada
    public static float intensity(float competence){
        return generator.nextFloat()*competence;
    }
    
    //Método que devuelve si un arma/escudo se descarta
    public static boolean discardElement(int usesLeft) {
        if (usesLeft == 0) return true;
        return generator.nextInt(MAX_USES) >= usesLeft;
    }
    
   public static Directions nextStep(Directions preference,ArrayList<Directions> validMoves,float intelligence){
        Directions salida;
        float prob = Dice.randomIntelligence();

        if (prob < intelligence) {
            // Elegimos la preferida
            salida = preference;
        } else {
            // Elegimos una aleatoria distinta de la preferida
            ArrayList<Directions> alternativas = new ArrayList<>(validMoves);
            alternativas.remove(preference);

            // Si no queda ninguna alternativa (solo estaba la preferida),
            // devolvemos la preferida igualmente.
            if (alternativas.isEmpty()) {
                salida = preference;
            } else {
                int random = generator.nextInt(alternativas.size());
                salida = alternativas.get(random);
            }
        }

    return salida;
}

            

 
}
