package irrgarten;

import java.util.ArrayList;

public class Player extends LabyrinthCharacter {
    // Constantes
    private static final int MAX_WEAPONS = 2;
    private static final int MAX_SHIELDS = 3;
    private static final int INITIAL_HEALTH = 10;
    private static final int HITS2LOSE = 3;
    private static final int NO_POSITION = -1;

    // Atributos propios de Player
    private char number;
    private ArrayList<Weapon> weapons;
    private ArrayList<Shield> shields;
    private int consecutiveHits;
    private ShieldCardDeck shieldCardDeck;
    private WeaponCardDeck weaponCardDeck;
    // Constructor
    public Player(char number, float strength, float intelligence) {
        super("Player #" + number, intelligence, strength, INITIAL_HEALTH);
        this.number = number;
        this.weapons = new ArrayList<>();
        this.shields = new ArrayList<>();
        this.consecutiveHits = 0;
        weaponCardDeck= new WeaponCardDeck();
        shieldCardDeck= new ShieldCardDeck();
        setPos(NO_POSITION, NO_POSITION);
    }
    
    public Player(Player other) {
        super(other);
        this.number = other.number;
        this.consecutiveHits = other.consecutiveHits;

        this.weapons = new ArrayList<>(other.weapons);
        this.shields = new ArrayList<>(other.shields);

        this.weaponCardDeck = other.weaponCardDeck;
        this.shieldCardDeck = other.shieldCardDeck;
    }

    
    // Resucitar
    public void resurrect() {
        weapons.clear();
        shields.clear();
        setHealth(INITIAL_HEALTH);
        resetHits();
    }

    // Suma armas
    public float sumWeapons() {
        float suma = 0f;
        for (Weapon w : weapons)
            suma += w.attack();
        return suma;
    }

    // Suma escudos
    public float sumShields() {
        float suma = 0f;
        for (Shield s : shields)
            suma += s.protect();
        return suma;
    }

    // Ataque = fuerza base + armas
    @Override
    public float attack() {
        return getStrength() + sumWeapons();
    }

    // Defensa delega en manageHit
    
    @Override
    public boolean defend(float receivedAttack) {
        return manageHit(receivedAttack);
    }

    @Override
    public String toString() {
        return "Player["
                + super.toString()
                + ", consecutiveHits=" + consecutiveHits
                + ", weapons=" + weapons.size()
                + ", shields=" + shields.size()
                + "]";
    }



    public Weapon newWeapon() {
        return weaponCardDeck.nextCard();
    }

    public Shield newShield() {
        return shieldCardDeck.nextCard();
    }

    public float defensiveEnergy() {
        return getIntelligence() + sumShields();
    }

    public void resetHits() {
        consecutiveHits = 0;
    }

    public void incConsecutiveHits() {
        consecutiveHits++;
    }

    public char getNumber() {
        return number;
    }
    public void receiveWeapon(Weapon w) {
        for (int i = weapons.size() - 1; i >= 0; i--) {
            Weapon wi = weapons.get(i);
            if (wi.discard()) {
                weapons.remove(i);
            }
        }
        if (weapons.size() < MAX_WEAPONS) {
            weapons.add(w);
        }
    }

    public void receiveShield(Shield s) {
        for (int i = shields.size() - 1; i >= 0; i--) {
            Shield si = shields.get(i);
            if (si.discard()) {
                shields.remove(i);
            }
        }
        if (shields.size() < MAX_SHIELDS) {
            shields.add(s);
        }
    }

    public void receiveReward() {
        int wReward = Dice.weaponsReward();
        int sReward = Dice.shieldsReward();

        for (int i = 0; i < wReward; i++) {
            receiveWeapon(newWeapon());
        }

        for (int i = 0; i < sReward; i++) {
            receiveShield(newShield());
        }

        int extraHealth = Dice.healthReward();
        setHealth(getHealth() + extraHealth);
    }

    public Directions move(Directions direction, ArrayList<Directions> validMoves) {
        int size = validMoves.size();
        boolean contained = validMoves.contains(direction);

        if (size > 0 && !contained) {
            return validMoves.get(0);
        } else {
            return direction;
        }
    }

    public boolean manageHit(float receivedAttack) {
        float defense = defensiveEnergy();

        if (defense < receivedAttack) {
            gotWounded();
            incConsecutiveHits();
        } else {
            resetHits();
        }

        boolean lose;
        if (consecutiveHits == HITS2LOSE || dead()) {
            resetHits();
            lose = true;
        } else {
            lose = false;
        }
        return lose;
    }
}
