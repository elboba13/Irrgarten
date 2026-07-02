/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package irrgarten.app;

import irrgarten.Game;
import irrgarten.UI.UI;
import irrgarten.UI.GraphicalUI;
import irrgarten.controller.Controller;

public class Main {
    private static int numPlayers=1;
    public static void main(String[] args) {
        Game game = new Game(numPlayers);     // Modelo
        UI view = new GraphicalUI(); // Vista
        Controller controller = new Controller(game, view); // Controlador
        controller.play();          // Empieza el juego
    }
}

