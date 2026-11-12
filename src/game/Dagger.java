package game;

public class Dagger extends Item{
	
	public Dagger() {
		super("dagger",false);
	}
	
	
	@Override
	public void use() {
		if(Game.currentRoom.getName().equals("Captains Quarters")) {
			Game.print("You stab the heart and win");
		}
		else {
			Game.print("There is nothing to stab");
		}
	}
	

}
