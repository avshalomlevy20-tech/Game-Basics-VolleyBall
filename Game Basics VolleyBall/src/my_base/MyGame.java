package my_base;

import java.awt.Color;
import java.awt.Component;
import javax.swing.SwingUtilities;
import base.Game;
import base.GameCanvas;
import base.GameContent;
import base.GameDashboard;
import my_ui_elements.*;

public class MyGame extends Game {

    @Override
    protected void initCanvas() {
        GameCanvas canvas = Game.UI().canvas();
        canvas.setMouseHandler(Game.MouseHandler());
        canvas.setBackground(Color.WHITE);
        canvas.setBackgroundImage("resources/background1.jpg");
        canvas.setFocusable(true); 
    }
    
    @Override
    protected void initDashboard() {
        super.initDashboard();
        GameDashboard dashboard = Game.UI().dashboard();
        dashboard.setBackground(Color.BLACK);
        
        dashboard.addUIElement(new AddButton("addButton", "Add", 540, 40));
        dashboard.addUIElement(new EditPolygonButton("editButton", "Edit", 60, 40));
        dashboard.addUIElement(new RotatePolygonButton("rotateButton", "Rotate", 60, 100));
        dashboard.addUIElement(new DirectionCombo(280, 40));
        dashboard.addUIElement(new ChangeButton("changeButton", "Change", 540, 100));
    }
    
    public static void main(String[] args) {
        MyGame game = new MyGame();
        MyContent myContent = new MyContent();
        game.setGameContent(myContent);
        
        MyPeriodicLoop periodicLoop = new MyPeriodicLoop();
        periodicLoop.setContent(myContent);
        game.setPeriodicLoop(periodicLoop);

        MyKeyboardListener keyListener = new MyKeyboardListener(myContent);
        game.setKeyboardListener(keyListener);
        
        game.initGame();

        // התיקון האוטומטי: מנטרל את הפוקוס של הכפתורים בלוח
        SwingUtilities.invokeLater(() -> {
            if (Game.UI().canvas() != null) {
                Game.UI().canvas().setFocusable(true);
                Game.UI().canvas().requestFocusInWindow();
            }
            // לולאה שעוברת על כל רכיבי ה-Dashboard ומבטלת להם את היכולת "לגנוב" מקלדת
            if (Game.UI().dashboard() != null) {
                Game.UI().dashboard().setFocusable(false);
                for (Component c : Game.UI().dashboard().getComponents()) {
                    c.setFocusable(false);
                }
            }
        });
    }
}