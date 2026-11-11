package game;

public class LadderRung extends Item {
	private boolean usedTool;
		public LadderRung() {
			super("ladderrung",false);
			usedTool = false;
		}
		@Override
		public void use() {
			if (Game.currentRoom.getName().equals("Main Deck")) {
				if (usedTool) {
					Game.print("You already fixed the ladder");
				} else {
					Game.currentRoom.getExit(4).setLock(false);
					usedTool = true;
					Game.print("Using the rung, you are able to fix the ladder");
				}
			} else
				Game.print("You don't see any way to use the rung…");
		}
}
