package game;

import java.util.ArrayList;

public class World {
	
	public static ArrayList<Room> rooms = new ArrayList<>();
	
	public static Room buildWorld() {
		Room  mainDeck= new Room("Main Deck");
		Room  captainsQuarters= new Room("Captains Quarters");
		Room  crowsNest= new Room("Crow's Nest");
		Room  shipFront= new Room("Ship Front");
		Room  lowerDeck= new Room("Lower Deck");
		Room  prison= new Room("Prison");
		Room  gunpowderStorage= new Room("Gunpowder Storage");
		
		gunpowderStorage.setLock(true);
		captainsQuarters.setLock(true);
		prison.setLock(true);
		crowsNest.setLock(true);
		
		Item prisonKey= new prisonKey();
		Item sword= new Sword();
		Item hammer = new Hammer();
		Item nails = new Nails();
		Item captainsKey = new captainsKey ();
		Item dagger = new Dagger();
		Item cannon = new Cannon();
		
		captainsQuarters.addExit(mainDeck, 0);
		mainDeck.addExit(crowsNest,4);
		mainDeck.addExit(shipFront, 0);
		mainDeck.addExit(captainsQuarters, 1);
		mainDeck.addExit(lowerDeck,5);
		crowsNest.addExit(mainDeck, 5);
		shipFront.addExit(mainDeck, 1);
		prison.addExit(lowerDeck, 0);
		lowerDeck.addExit(gunpowderStorage, 0);
		lowerDeck.addExit(prison, 1);
		lowerDeck.addExit(mainDeck, 4);
		gunpowderStorage.addExit(lowerDeck, 1);
		
		NPC sailor= new Sailor();
		
		lowerDeck.addNPC(sailor);
		
		mainDeck.addItem(cannon);
		lowerDeck.addItem(nails);
		mainDeck.addItem(hammer);
		prison.addItem(captainsKey);
		crowsNest.addItem(sword);
		gunpowderStorage.addItem(prisonKey);
		shipFront.addItem(dagger);
		
		return mainDeck;
	}
	
}
