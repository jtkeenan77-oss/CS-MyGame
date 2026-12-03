package game;

public class Sword extends Item {

	public Sword() {
		super("sword",false);
	}
	
	@Override
	public void updateRoomDescription() {
		String name=Game.currentRoom.getName();
		String desc="\nThe high vantage point lets you see everything around you, though it is all empty water.\n"
				+ "The platform your standing on is very unstable and poorly built. \n"
				+ "\n"
				+ "You can go down to the Main Deck";
		Game.updateDescription(name, desc);
	}

}
