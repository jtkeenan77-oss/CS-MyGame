package game;

public class Soap extends Item{
	public Soap() {
		super("soap",false);
	}
	
	public void use() {
		Game.status="clean";
		Game.print("You don't smell terrible now");
	}

}
