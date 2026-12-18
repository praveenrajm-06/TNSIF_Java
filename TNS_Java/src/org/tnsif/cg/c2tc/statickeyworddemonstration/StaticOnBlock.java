package org.tnsif.cg.c2tc.statickeyworddemonstration;
class LudoApp
{
	static int maxPlayers;
	static int tokensPerPlayer;
	static String playerName;
	
	//static block
	static
	{
		maxPlayers=4;
		tokensPerPlayer=4;
		playerName=("hahaa");
		System.out.println("Static block : Ludo rules loaded");
		System.out.println("-----------");
	}

	void showPlayer()
	{
		
		System.out.println(playerName +" has "+tokensPerPlayer +" tokens");
		
	}
}

public class StaticOnBlock {

	public static void main(String[] args) {
		
		System.out.println("-----------");
		System.out.println("Max players :"+LudoApp.maxPlayers);
		System.out.println("playersname :"+LudoApp.playerName);
	}

}