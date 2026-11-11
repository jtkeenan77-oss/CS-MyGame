package game;

public class Bar extends Item {
	private boolean usedTool;
		public Bar() {
			super("bar",false);
			usedTool = false;
		}
		@Override
		public void use() {
			if (Game.currentRoom.getName().equals("Lower Deck")) {
				if (usedTool) {
					Game.print("You already opened the door");
				} else {
					Game.currentRoom.getExit(0).setLock(false);
					usedTool = true;
					Game.print("Using the bar, you are able to pry open the door");
				}
			} else
				Game.print("You don't see any way to use the bar…");
		}
}
