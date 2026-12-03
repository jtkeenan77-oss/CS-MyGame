package game;

public class Dagger extends Item{
	
	public Dagger() {
		super("dagger",false);
	}
	
	
	@Override
	public void use() {
		if(Game.currentRoom.getName().equals("Captains Quarters")) {
			Game.winCondition=true;
		}
		else {
			Game.print("There is nothing to stab");
		}
	}
	
	@Override
	public void updateRoomDescription() {
		String name=Game.currentRoom.getName();
		String desc="\n"
				+ "The slightly raised deck towards the front of the ship allows you to peak down\n"
				+ "to the waves ramming the ship. There is series of debris on the deck including\n"
				+ "many broken wood fragments.\n"
				+ "\n"
				+ "You can go west back to the Main Deck";
		Game.updateDescription(name, desc);
	}
	

}
