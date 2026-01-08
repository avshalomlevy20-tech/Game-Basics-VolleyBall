package my_base;

import base.Game;
import base.PeriodicLoop;

public class MyPeriodicLoop extends PeriodicLoop {
    private MyContent content;

    public void setContent(MyContent content) {
        this.content = content;
    }

    @Override
    public void execute() {
        super.execute(); // מפעיל את הטיימר המובנה
        if (content == null) return;

        // הפעלת עדכון הפיזיקה
        content.update();
        
        // ציור מחדש של הקנבס
        if (Game.UI().canvas() != null) {
            Game.UI().canvas().repaint();
        }
    }
}