package game;

public class Bar extends Item {
	private boolean usedTool;
		public Bar() {
			super("bar",false);
			usedTool = false;
		}
		@Override
		public void use() {
			Game.print("Functionality not finished, will be used to interact with npc");
		}
}
