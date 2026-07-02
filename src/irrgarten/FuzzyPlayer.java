package irrgarten;
import java.util.ArrayList;
public class FuzzyPlayer extends Player{
    
    public FuzzyPlayer(Player other){
        super(other);
    }
    
    @Override
    public Directions move(Directions direction, ArrayList<Directions> validMoves) {
        // dirección base que usaría Player
        Directions preferred = super.move(direction, validMoves);

        // “fuzzificamos” esa dirección usando la inteligencia
        return Dice.nextStep(preferred, validMoves, getIntelligence());
    }
    
    // Ataque:
    // armas + intensidad aleatoria basada en la fuerza
    @Override
    public float attack() {
        float weaponsEnergy = sumWeapons();                 // de Player
        float fuzzyStrength = Dice.intensity(getStrength()); 
        return weaponsEnergy + fuzzyStrength;
    }

    // Energía defensiva:
    // escudos + intensidad aleatoria basada en la inteligencia
    @Override
    public float defensiveEnergy() {
        float shieldsEnergy = sumShields();                     // de Player
        float fuzzyIntelligence = Dice.intensity(getIntelligence());
        return shieldsEnergy + fuzzyIntelligence;
    }
    
    @Override
    public String toString() {
        return "Fuzzy" + super.toString();
    }
}
