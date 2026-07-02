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

public class Labyrinth {
    //Símbolos de celda
    private static final char OBSTACLE = 'X';
    private static final char EMPTY = '-';
    private static final char MONSTER = 'M';
    private static final char EXIT = 'E';
    private static final char COMBAT = 'C';
    private static final char FUZZY= 'F';
    //Dimensiones
    private final int nRows;
    private final int nCols;

    //Tablas paralelas
    private final Monster[][] monsters; // referencias a monstruos
    private final Player[][] players;  // referencias a jugadores
    private final char[][] labyrinth;    // estado de la celda (X, -, M, E, C)

    //Índices para acceder a int[2] (posición fila-columna)
    public static final int ROW = 0;
    public static final int COL = 1;
    
    //Posición de la salida
    private final int exitRow;
    private final int exitCol;
    
    //Constructor
    public Labyrinth(int nRows, int nCols, int exitRow, int exitCol){
        this.nRows = nRows;
        this.nCols = nCols;
        this.exitRow = exitRow;
        this.exitCol = exitCol;

        // Inicializamos las tablas
        this.monsters = new Monster[nRows][nCols];
        this.players = new Player[nRows][nCols];
        this.labyrinth = new char[nRows][nCols];
        
        //Todas las casillas empiezan vacias
        for(int i=0;i<nRows;i++){
            for(int j=0;j<nCols;j++){
                labyrinth[i][j]=EMPTY;
            }
        }
        //Creamos salida
        if (posOK(exitRow, exitCol)) {
            labyrinth[exitRow][exitCol] = EXIT;
        }

    }
    
    //Métodos
    
    //Método que indica si la posición proporcionada está dentro del laberinto.
    public boolean posOK(int row, int col) {
        return row >= 0 && row < nRows && col >= 0 && col < nCols;
    }
    
    //Método que devuelve si el jugador ha llegado a la saldia
    public boolean haveAWinner() {
        return posOK(exitRow, exitCol) && players[exitRow][exitCol] != null;
    }

    //Método que añade un monstruo en la posición suministrada
    public void addMonster(int row, int col, Monster monster){
        if(posOK(row,col) && labyrinth[row][col] != EXIT){
            monster.setPos(row, col);
            monsters[row][col]=monster;
            labyrinth[row][col] = MONSTER;
        }
    }
    
    //Método que devuelve si una posición tiene un monstruo
    public boolean monsterPos(int row, int col) {
        return posOK(row, col) && labyrinth[row][col] == MONSTER;
    }

    //Método que devuelve si una casilla esta vacia
    public boolean emptyPos(int row, int col) {
        return posOK(row, col) && labyrinth[row][col] == EMPTY;
    }
    
    //Método que devuelve si la posición indicada es la de salida
    public boolean exitPos(int row, int col) {
        return posOK(row, col) && labyrinth[row][col] == EXIT;
    }
    
    //Método que devuelve si la posición indicada es un combate
    public boolean combatPos(int row, int col) {
        return posOK(row, col) && labyrinth[row][col] == COMBAT;
    }
    
    //Método que devuelve si el jugador puede pisar la casilla [row][col]
    public boolean canStepOn(int row, int col) {
        if (!posOK(row, col)) {
            return false;
        }
        char ch = labyrinth[row][col];
        return ch == EMPTY || ch == MONSTER || ch == EXIT;
    }
    
    //Método que actualiza el estado de una casilla
    public void updateOldPos(int row, int col) {
        if (!posOK(row, col)) {
            return;
        }
        if (labyrinth[row][col] == COMBAT) {
            labyrinth[row][col] = MONSTER;
        } else if(labyrinth[row][col] != EXIT) {
            labyrinth[row][col] = EMPTY;
        }
        // al irse el jugador, limpiamos su referencia en esa celda
        players[row][col] = null;
    }
    
    //Método que genera una cadena que representa el tablero
    public String toString() {
        String tablero = "";
        for (int i = 0; i < nRows; i++) {
            for (int j = 0; j < nCols; j++) {
                tablero += labyrinth[i][j] + " ";
            }
            tablero += "\n";
        }
        return tablero;
    }
    
    //Método que calcula a que posición iriamos respecto a nuestra posición actual
    public int[] dir2Pos(int row, int col, Directions d){
        int nrow=row;
        int ncol=col;
        switch(d){
            case UP: nrow--; break;
            case DOWN: nrow++; break;
            case RIGHT: ncol++; break;
            case LEFT: ncol--; break;
            default: break;
        }
        return new int[] {nrow, ncol};
    }
    
    //Método que genera una posición aleatoria q este vacia
    public int[] randomEmptyPos() {
        int nrow = Dice.randomPos(nRows);
        int ncol = Dice.randomPos(nCols);
        while (!emptyPos(nrow, ncol)) {
            nrow = Dice.randomPos(nRows);
            ncol = Dice.randomPos(nCols);
        }
        return new int[]{nrow, ncol};
    }

    public Monster putPlayer(Directions direction, Player player){
        int oldRow=player.getRow();
        int oldCol=player.getCol();
        int[] newPos=dir2Pos(oldRow,oldCol,direction);
        Monster monster=putPlayer2D(oldRow,oldCol,newPos[ROW],newPos[COL],player);
        return monster;
    }
    
    public Monster putPlayer2D(int oldRow, int oldCol, int row, int col, Player player){
            Monster output=null;
            // 1. Comprobar si la casilla es transitable
            if(canStepOn(row,col)){
                // 2. Si el jugador ya estaba en otra casilla
                if(posOK(oldRow,oldCol)){
                    Player p=players[oldRow][oldCol];
                    if(p==player){
                        updateOldPos(oldRow,oldCol);
                        players[oldRow][oldCol]=null;
                    }
                }
                // 3. Comprobar si hay un monstruo en la nueva celda
                if(monsterPos(row,col)){
                   labyrinth[row][col]=COMBAT;
                   output=monsters[row][col];
                }
                //Si no hay monstruo, hay un jugador
                else{
                    char number=player.getNumber();
                    labyrinth[row][col]=number;
                }
                players[row][col]=player;
                player.setPos(row, col);
            }
            return output;
    }
    
    public ArrayList<Directions> validMoves(int row, int col){
            ArrayList<Directions> output= new ArrayList<>();
            if(canStepOn(row+1,col)){
                output.add(Directions.DOWN);
            }
            if(canStepOn(row-1,col)){
                output.add(Directions.UP);
            }
            if(canStepOn(row,col +1)){
                output.add(Directions.RIGHT);
            }
            if(canStepOn(row,col-1)){
                output.add(Directions.LEFT);
            }
            return output;
    } 
    
    public void spreadPlayers(ArrayList<Player> players){
        for(Player player: players){
            int[] pos= randomEmptyPos();
            putPlayer2D(-1,-1,pos[ROW],pos[COL],player);
        }
    }
    
    public void addBlock(Orientation orientation, int startRow, int startCol, int length){
        int incRow,incCol;
        if(orientation==Orientation.VERTICAL){
            incRow=1;
            incCol=0;
        }
        else{
            incRow=0;
            incCol=1;
        }
        int row = startRow;
        int col = startCol;
        while (posOK(row, col) && emptyPos(row, col) && length > 0) {
            labyrinth[row][col]=OBSTACLE;
            length--;
            row += incRow;
            col += incCol;
        }
    }
    
    public void replacePlayer(Player oldPlayer, Player newPlayer) {
        int row = oldPlayer.getRow();
        int col = oldPlayer.getCol();

        if (!posOK(row, col)){
            return;
        }
        players[row][col] = newPlayer;
        labyrinth[row][col]= FUZZY;

        // El nuevo jugador debe tener sus coordenadas actualizadas
        newPlayer.setPos(row, col);

    }   
    
}

