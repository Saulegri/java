package Shooter;

import Console.GameConsole;

public class Main {
    public static void main(String[] args) {

        var game = new ShooterGame("Shooter Game");
        var console = new GameConsole<>(game);
        int index = console.addPlayer();
        console.playGame(index);

    }
}
