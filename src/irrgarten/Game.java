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
public class Game {
    //Atributos
    private static final int MAX_ROUNDS=10;
    private final ArrayList<Player> players = new ArrayList<>();
    private final ArrayList<Monster> monsters = new ArrayList<>();
    private Labyrinth labyrinth;
    private int currentPlayerIndex;
    private Player currentPlayer;
    private String log="";
    
    private final int nRows=10 ,nCols=10, exitRow=3,exitCol=3;
    
    //Constructor
    public Game(int nPlayers){ //Preguntar pq constructor publico
        //Creamos jugadores
        for(int i=0;i<nPlayers;i++){
            char num= (char) (i +1 +'0');
            players.add(new Player(num,Dice.randomIntelligence(), Dice.randomStrength()));
        }
        
        //Creamos tablero y configuramos
        labyrinth = new Labyrinth(nRows, nCols, exitRow, exitCol);
        configureLabyrinth();
        labyrinth.spreadPlayers(players);
        
        //Asignamos quien empieza
        currentPlayerIndex=Dice.whoStarts(nPlayers);
        currentPlayer= players.get(currentPlayerIndex);
    }
    
    //Métodos
    public boolean finished(){
        return labyrinth.haveAWinner();
    }
    
    public GameState getGameState() {
        // Laberinto
        String labStr = labyrinth.toString();

        // Jugadores
        String playersStr = "";
        for (Player p : players) {
            playersStr += p.toString() + "\n";
        }

        // Monstruos
        String monstersStr = "";
        for (Monster m : monsters) {
            monstersStr += m.toString() + "\n";
        }

        // Índice del jugador actual
        int curr = currentPlayerIndex;

        // ¿Hay ganador?
        boolean winner = finished();

        // Log acumulado (ya es String)
        String logStr = log;

        return new GameState(
                labStr,
                playersStr,
                monstersStr,
                curr,
                winner,
                logStr
        );
    }
    
    public void configureLabyrinth(){
        //Manejamos jugadores
        /*
         012345678910
       0 XXXXXXXXXXXX
       1 XX----M--XXX          
       2 XXXX--X--XXX          
       3 XXXE----XXXX        
       4 XM---X-M--XX           
       5 XXXXXXXXXXXX
        */
        //Creamos los monstruos
        // Marco (borde)
        labyrinth.addBlock(Orientation.HORIZONTAL, 0, 0, 10); // fila superior
        labyrinth.addBlock(Orientation.HORIZONTAL, 9, 0, 10); // fila inferior
        labyrinth.addBlock(Orientation.VERTICAL,   1, 0, 8);  // borde izquierdo (sin esquinas ya hechas)
        labyrinth.addBlock(Orientation.VERTICAL,   1, 9, 8);  // borde derecho

        labyrinth.addBlock(Orientation.HORIZONTAL, 1, 1, 1);  // col 1
        labyrinth.addBlock(Orientation.HORIZONTAL, 1, 8, 1);  // col 8

        labyrinth.addBlock(Orientation.HORIZONTAL, 2, 1, 3);  // cols 1..3
        labyrinth.addBlock(Orientation.HORIZONTAL, 2, 6, 1);  // col 6
        labyrinth.addBlock(Orientation.HORIZONTAL, 2, 8, 1);  // col 8

        labyrinth.addBlock(Orientation.HORIZONTAL, 3, 1, 2);  // cols 1..2
        labyrinth.addBlock(Orientation.HORIZONTAL, 3, 7, 2);  // cols 7..8

        labyrinth.addBlock(Orientation.HORIZONTAL, 4, 3, 1);  // col 3
        labyrinth.addBlock(Orientation.HORIZONTAL, 4, 5, 1);  // col 5
        labyrinth.addBlock(Orientation.HORIZONTAL, 4, 7, 2);  // cols 7..8

        labyrinth.addBlock(Orientation.HORIZONTAL, 5, 0, 10); // toda la fila

        Monster m1 = new Monster("m1",5,4);
        Monster m2= new Monster("m2",4,5);
        Monster m3= new Monster("m3",3,7);
        Monster m4= new Monster("m4",8,4);

        monsters.add(m1);
        monsters.add(m2);
        monsters.add(m3);
        monsters.add(m4);
        labyrinth.addMonster(1, 6, m1);
        labyrinth.addMonster(4, 1, m2);
        labyrinth.addMonster(4, 7, m3);
        labyrinth.addMonster(8, 4, m4);

    }

   public void nextPlayer() {
    if (players.isEmpty()) return;                 // por seguridad
    currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
    currentPlayer      = players.get(currentPlayerIndex);
    }

    
    // Añade mensajes al final del log con salto de línea
    public void logPlayerWon() {
        log += "El jugador: " + currentPlayerIndex + " ha ganado el combate.\n";
    }

    public void logMonsterWon() {
        log += "El monstruo ha ganado el combate.\n";
    }

    public void logResurrected() {
        log += "El jugador: " + currentPlayerIndex+ " ha resucitado.\n";
    }

    public void logPlayerSkipTurn() {
        log += "El jugador ha perdido el turno por estar muerto.\n";
    }

    public void logPlayerNoOrders() {
        log += "El jugador no ha seguido las instrucciones del jugador humano (no fue posible).\n";
    }

    public void logNoMonster() {
        log += "El jugador se ha movido a una celda vacía o no le ha sido posible moverse.\n";
    }

    public void logRounds(int rounds, int max) {
        log += "Se han producido " + rounds + " de " + max + " rondas de combate.\n";
    }
    
    public Directions actualDirection(Directions preferredDirection) {
        // 1. Obtener la posición actual
        int currentRow = currentPlayer.getRow();
        int currentCol = currentPlayer.getCol();

        // 2. Consultar movimientos válidos en el laberinto
        ArrayList<Directions> validMoves = labyrinth.validMoves(currentRow, currentCol);

        // 3. Pedir al jugador que decida su movimiento (según su lógica interna)
        Directions output = currentPlayer.move(preferredDirection, validMoves);

        // 4. Devolver la dirección realmente elegida
        return output;
    }

    
    
    public GameCharacter combat(Monster monster){
        float playerAttack=currentPlayer.attack();
        boolean lose= monster.defend(playerAttack);
        int rounds=0;
        GameCharacter winner=GameCharacter.PLAYER;//Inicializamos a vacio
        //Sino, ejecutamos el resto de combates
        while(!lose && (rounds<MAX_ROUNDS)){
            winner=GameCharacter.MONSTER;
            rounds++;
            float monsterAttack= monster.attack();
            lose=currentPlayer.defend(monsterAttack);
            if(!lose){
                playerAttack=currentPlayer.attack();
                winner=GameCharacter.PLAYER;
                lose=monster.defend(playerAttack);
            }       
            
        }
        logRounds(rounds, MAX_ROUNDS); //Registramos información
        return winner;
    }
    
    public boolean nextStep(Directions preferredDirection){
        boolean endGame=false;
        if(!currentPlayer.dead()){
            //Determinamos dirección real
            Directions direction=actualDirection(preferredDirection);
            if(direction!=preferredDirection){
                logPlayerNoOrders();
            }
            Monster monster=labyrinth.putPlayer(direction, currentPlayer); //Intentamos mover al jugador
            if(monster==null){ //No hay monstruo
                logNoMonster();
            }
            else{  //COMBATE
                GameCharacter winner=combat(monster);
                manageReward(winner);
            }
        }
        else{ //Si estamos muertos
            manageResurrection();
        }
        endGame=finished();
        if(!endGame){
            nextPlayer();
        }
        return endGame;
    }
    
    public void manageReward(GameCharacter winner){
        if(winner==GameCharacter.PLAYER){ //Si ganamos, somos recompensados
            currentPlayer.receiveReward();
            logPlayerWon();
        }
        else{
            logMonsterWon();
        }
    }
    
    public void manageResurrection(){
        boolean resurrect= Dice.resurrectPlayer();
        if(resurrect){
            FuzzyPlayer fuzzy = new FuzzyPlayer (currentPlayer); //Creamos copia de current pero como fuzzy
            currentPlayer= fuzzy;           //Actualizamos current
            currentPlayer.resurrect(); //Heredamos el método resurrect
            players.set(currentPlayerIndex, currentPlayer);
            labyrinth.replacePlayer(currentPlayer, fuzzy);  //Nuevo método para sustituir
            logResurrected();
        }
        else{
            logPlayerSkipTurn();
        }
    }
    
    
    
}
