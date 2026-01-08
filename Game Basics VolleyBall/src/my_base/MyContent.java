package my_base;

import base.Game;
import base.GameCanvas;
import base.GameContent;
import my_game.MyBall;
import my_game.MyCharacter;
import ui_elements.ScreenPoint;

public class MyContent extends GameContent {
    private MyBall myBall;
    private MyCharacter player1;
    private MyCharacter player2;

    @Override public void initContent() {}

    public void addCharacter() {
        GameCanvas canvas = Game.UI().canvas();
        if (canvas == null) return;

        int floorY = canvas.getHeight() - 200;

        if (player1 == null) {
            player1 = new MyCharacter("Player1");
            player1.setLocation(new ScreenPoint(350, floorY));
            player1.addToCanvas();
        }
        if (player2 == null) {
            player2 = new MyCharacter("Player2");
            player2.setLocation(new ScreenPoint(550, floorY));
            player2.addToCanvas();
        }
        if (myBall == null) {
            myBall = new MyBall();
            myBall.addToCanvas();
        }

        // --- התיקון הקריטי ---
        canvas.setFocusable(true);
        canvas.requestFocusInWindow();
    }

    @Override
    public void update() {
        if (myBall != null) {
            myBall.updatePhysics();
            if (player1 != null) {
                player1.updatePhysics();
                myBall.checkAndHandleCollision(player1);
            }
            if (player2 != null) {
                player2.updatePhysics();
                myBall.checkAndHandleCollision(player2);
            }
        }
    }

    public MyCharacter getPlayer1() { return player1; }
    public MyCharacter getPlayer2() { return player2; }
}