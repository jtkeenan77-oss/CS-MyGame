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
		
		
		@Override
		public void updateRoomDescription() {
			String name=Game.currentRoom.getName();
			String desc="\nCareful not to light a match, there are several highly explosive barrels around filled with\n"
					+ "gunpowder. Some powder has leaked onto the floor from the cracks in the barrels, and rot has caused\n"
					+ "some of their structures to go weak.\n"
					+ "\n"
					+ "you can go west back to the Lower Deck";
			Game.updateDescription(name, desc);
		}
}
