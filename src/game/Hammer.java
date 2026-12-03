package game;

import java.util.Iterator;

public class Hammer extends Item{
	
	public Hammer() {
		super("hammer",false);
	}
	
	
	@Override
	public void use() {
		if(Game.currentRoom.getName().equals("Main Deck") && !Game.currentRoom.getExit(4).isLocked()) {
			Game.print("The ladder is already fixed");
		}
		else if(Game.currentRoom.getName().equals("Main Deck")) {
			Iterator iter = Game.inventory.iterator();
			while(iter.hasNext()) {
				Item i=(Item) iter.next();
				if(i.getName().equals("nails")) {
					Game.currentRoom.getExit(4).setLock(false);
					Game.print("Using the hammer and nails you are able to fix the ladder to the crows nest");
					iter.remove();
					return;
				}
			}
			Game.print("If only you had some nails you might be able to do something");
			return;
			
		}
		Game.print("You see no way to use the hammer here");
		return;
	}
	
	@Override
	public void updateRoomDescription() {
		String name=Game.currentRoom.getName();
		String desc=
				"\nA long deck made of old rotting wood,\n"
				+ "It would be extremely easy to get a splinter here. There are cannons leaning\n"
				+ "over the side of the ship and the air is fresh from the sea breeze.\n"
				+ "\n"
				+ "You can go up to the Crow's Nest, east to the Ships front, Down to\n"
				+ "the lower deck, or west to the captains Quarter's ";
		Game.updateDescription(name, desc);
	}

}
