package game;

public class captainsKey extends Item {
	private boolean usedTool;
		public captainsKey() {
			super("captainskey",false);
			usedTool = false;
		}
		@Override
		public void use() {
			if (Game.currentRoom.getName().equals("Main Deck")) {
				if (usedTool) {
					Game.print("You already opened the captains door");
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
			String desc="\nmany skeletons are scattered around this room, how long they have been here nobody knows.\n"
					+ "The people placed in her would have been the most dangerous in all of the seven sea's.\n"
					+ "\n"
					+ "You can go east to the Lower Deck";
			Game.updateDescription(name, desc);
		}
}
