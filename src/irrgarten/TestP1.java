/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package irrgarten;

/**
 *
 * @author dario
 */
public class TestP1 {
    public static void main(String[] args){
        testEnums();
        System.out.println();

        testWeaponShield();
        System.out.println();

        testGameState();
        System.out.println();

        testDice();
    }
    
    private static void testEnums() {
        System.out.println("[1] Probando enums...");

        // Directions
        System.out.print("Directions: ");
        for (Directions d : Directions.values()) { // Recorremos el array del enum
            System.out.print(d + " ");
        }
        System.out.println();

        // Orientation
        System.out.print("Orientation: ");
        for (Orientation o : Orientation.values()) {
            System.out.print(o + " ");
        }
        System.out.println();

        // GameCharacter
        System.out.print("GameCharacter: ");
        for (GameCharacter g : GameCharacter.values()) {
            System.out.print(g + " ");
        }
        System.out.println("\n");
    }
    
    private static void testWeaponShield(){
        System.out.println("Probando Weapon & Shield");
        //Creamos objetos
        Weapon w=new Weapon(3.5f,2);
        Shield s=new Shield(1.5f,3);
        
        //Usamos los métodos
        System.out.println("Ataques");
        System.out.println("attack()=" + w.attack());
        System.out.println("attack()=" + w.attack());
        
        System.out.println("Protecciones");
        System.out.println("protect()=" + s.protect());
        System.out.println("protect()=" + s.protect());
        
        System.out.println("Desechar");
        System.out.println("w_discard? " + w.discard());
        System.out.println("s_discard? " + s.discard());
        
        System.out.println("toString");
        System.out.println("w_string=" + w.toString());
        System.out.println("s_string=" + s.toString());
    }
    
    private static void testGameState() {
        System.out.println("Probando GameState");
        //Creamos objetos
        GameState g= new GameState("Laberinto","4","3",1,false,"Jugador 1 se enfrenta a monstruo");
         
        //Llamamos a los métodos
        System.out.println("Labyrinth: " + g.getLabyrinth());
        System.out.println("Players: " + g.getPlayers());
        System.out.println("Monsters: " + g.getMonsters());
        System.out.println("Current Player: " + g.getCurrentPlayer());
        System.out.println("Winner: " + g.getWinner());
        System.out.println("Log: " + g.getLog());
    }
    
    private static void testDice() {
    System.out.println("Probando Dice con 100 repeticiones...\n");

    int N = 100; // Número de iteraciones que comprobamos
    int resurrects = 0; //Número de resurreciones
    int discards = 0; //Número de descartes

    for (int i = 0; i < N; i++) {
        System.out.println("randomPos: " + Dice.randomPos(10));
        System.out.println("whoStarts: " + Dice.whoStarts(10));
        System.out.println("randomIntelligence: " + Dice.randomIntelligence());
        System.out.println("randomStrength: " + Dice.randomStrength());
        System.out.println("weaponsReward: " + Dice.weaponsReward());
        System.out.println("shieldsReward: " + Dice.shieldsReward());
        System.out.println("healthReward: " + Dice.healthReward());
        System.out.println("weaponPower: " + Dice.weaponPower());
        System.out.println("shieldPower: " + Dice.shieldPower());
        System.out.println("usesLeft: " + Dice.usesLeft());
        System.out.println("intensity(5.0): " + Dice.intensity(5.0f));

        // Para probabilidades, mejor contar
        if (Dice.resurrectPlayer()) resurrects++;
        if (Dice.discardElement(3)) discards++;

        System.out.println("-----------------------------");
    }

    // Mostramos resurreciones/descartes
    System.out.println("Resurrecciones: " + resurrects);
    System.out.println("Descartes con usesLeft=3: " + discards);
}

     
    
}
