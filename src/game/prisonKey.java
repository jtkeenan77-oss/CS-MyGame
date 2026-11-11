package game;

public class prisonKey extends Item {
	private boolean usedTool;
		public prisonKey() {
			super("prisonkey",false);
			usedTool = false;
		}
		@Override
		public void use() {
			if (Game.currentRoom.getName().equals("Lower Deck")) {
				if (usedTool) {
					Game.print("You already opened the prison door");
				} else {
					Game.currentRoom.getExit(1).setLock(false);
					usedTool = true;
					Game.print("Using the key, you are able to open the door");
				}
			} else
				Game.print("You don't see any way to use the key…");
		}
}
