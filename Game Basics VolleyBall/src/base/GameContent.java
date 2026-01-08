package base;

/*
 * This class should hold the content of the game, i.e., all characters and elements that are
 * related to the essence of the game.
 * 
 * It should be extended by concrete content and be given to the game as a parameter.
 */
public abstract class GameContent {

	public abstract void initContent();

	/**
	 * לוגיקת המשחק שרצה בכל פריים.
	 * כאן אנחנו מפעילים את תנועת הכדור הפיזיקלית.
	 */
	public void update() {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'update'");
	}
}
