package game;

public class Sailor extends NPC {

	public Sailor() {
		super("sailor");
	}

	@Override
	public void talk() {
		if(Game.status.equals("smelly")) {
			say("Im not talking to you until you don't smell terrible, take this soap");
			Game.inventory.add(new Soap());
			return;
		}
		else if(Game.status.equals("cursed")) {
			say("I don't wanna talk to you, you have a cursed aura");
			return;
		}
		
			say("Ahoy, matey");
			if(Game.currentRoom.getExit(0).isLocked()) {
				convoOne();
				return;
			}
			convoTwo();
			return;
			
	}

	public void convoOne() {
		String[] responses = { "Can you move?", "where are we?", "Who are you?" };
		int option = getResponse(responses);
		switch (option) {
		case 1:
			say("only if you give me my favorite sword, I lost it somewhere on the ship");
			break;
		case 2:
			say("We are in davy jones locker, the afterlife for pirates. There is no escape\nUnless you are able to destroy his heart locked in the captains quarters");
			break;
		case 3:
			say("I am but an old forgotten sailor, that used to crew the black pearl");
			break;
		}
	}

	public void convoTwo() {
		String[] responses = { "Can you move?", "where are we?", "Who are you?" };
		int option = getResponse(responses);
		switch (option) {
		case 1:
			say("I already moved for you");
			break;
		case 2:
			say("We are in davy jones locker, the afterlife for pirates. There is no escape\nUnless you are able to destroy his heart locked in the captains quarters");
			break;
		case 3:
			say("I am but an old forgotten sailor, that used to crew the black pearl");
			break;
		}
	}

	@Override
	public void give(Item i) {
		if (i.getName().equals("sword")) {
			say("I'll move for ya");
			Game.inventory.remove(i);
			Game.currentRoom.getExit(0).setLock(false);
		} else {
			say("I don't want that");
		}
	}

}
