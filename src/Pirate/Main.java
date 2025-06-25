package Pirate;

import Console.GameConsole;

public class Main {
    public static void main(String[] args) {

        Weapon weapon = Weapon.getWeaponByChar('P');
        System.out.println("weapon = "+ weapon + ", hitPoints=" +
                weapon.getHitPoints() + ", minLevel=" + weapon.getMinLevel());

        var list = Weapon.getWeaponsByLevel(1);
        list.forEach(System.out::println);

        Pirate jack = new Pirate("Jack");
        System.out.println(jack);

        PirateGame.getTowns(0).forEach(System.out::println);
        System.out.println("-----------------------------------------------------");
        PirateGame.getTowns(1).forEach(System.out::println);

        var game = new PirateGame("The Pirate Game");
        var console = new GameConsole<>(game);
        int index = console.addPlayer();
        console.playGame(index);

    }
}
