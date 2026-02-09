/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bunker_game;

import java.util.List;

/**
 *
 * @author user
 */
class GameEngine {
    List<Player> players;
    int currentPlayerIndex;
    Catastrophe catastrophe;
    int minSurvivors; // когда открывается threat

    void generatePlayers(int count);
    void generateCatastrophe();
    Player getCurrentPlayer();
    void nextPlayer();
    void vote(Player target, boolean yes);
    List<Player> getAlivePlayers();
    boolean isGameFinished();
    Threat getThreatCard();
    void reset();
}
