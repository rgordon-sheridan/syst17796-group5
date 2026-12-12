/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca.sheridancollege.group5.war.player;

import ca.sheridancollege.group5.war.model.PlayingCard;

/**
 *
 * @author Adamc
 */
public class ComputerPlayer extends Player {
    
    public ComputerPlayer(){
        super("Computer");
    }
  
    @Override
public PlayingCard play() {
    return playTopCard();
}
}
