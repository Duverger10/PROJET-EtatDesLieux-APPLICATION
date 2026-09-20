package org.example.application;

public class Launcher {

    public static void main(String[] args) {
        // Redirige immédiatement le lancement vers la classe de l'application JavaFX.
        // Cette astuce est essentielle pour packager ton projet en JAR exécutable (Fat JAR).
        Main.main(args);
    }
}